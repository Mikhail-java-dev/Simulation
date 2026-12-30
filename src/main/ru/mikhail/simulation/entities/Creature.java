package ru.mikhail.simulation.entities;

import ru.mikhail.simulation.behavior.ActivityType;
import ru.mikhail.simulation.behavior.BehaviorStrategy;
import ru.mikhail.simulation.behavior.Decision;
import ru.mikhail.simulation.map.WorldMap;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public abstract class Creature extends Entity {
    protected static int idCounter = 1;
    protected int id;
    protected int hp;
    protected int maxHp;
    protected int attackPower;
    protected final int speed;
    protected final int viewDistance;
    protected int age;
    protected final int maxAge;
    protected final int turnCost;
    protected BehaviorStrategy behaviorStrategy;
    protected final int reproductionHpThreshold;
    protected final int defaultReproductionCooldown;
    protected int currentReproductionCooldown;
    protected final int birthCost;


    public Creature(int hp, int maxHp, int attackPower, int speed, int viewDistance,
                    BehaviorStrategy behaviorStrategy, int maxAgeFrom, int maxAgeTo, int turnCost,
                    int reproductionHpThreshold, int defaultReproCooldown, int birthCost) {
        this.id = idCounter++;
        this.hp = hp;
        this.maxHp = maxHp;
        this.attackPower = attackPower;
        this.speed = speed;
        this.viewDistance = viewDistance;
        this.turnCost = turnCost;
        this.age = 0;
        this.maxAge = generateMaxAge(maxAgeFrom, maxAgeTo);
        this.behaviorStrategy = behaviorStrategy;
        this.reproductionHpThreshold = reproductionHpThreshold;
        this.defaultReproductionCooldown = defaultReproCooldown;
        this.currentReproductionCooldown = this.defaultReproductionCooldown;
        this.birthCost = birthCost;
    }

    public void makeMove(WorldMap worldMap, Coordinates from) {
        Decision strategicDecision = behaviorStrategy.makeDecision(worldMap, this);
        List<Coordinates> path = strategicDecision.targetCoordinates();
        ActivityType activity = path.isEmpty() ? ActivityType.IDLE : strategicDecision.activityType();
        Coordinates targetCell = path.isEmpty() ? from : path.get(path.size() - 1);

        switch (activity) {
            case MOVE -> move(worldMap, from, targetCell);
            case IDLE -> {
            }
            case EAT -> eat(worldMap, from, targetCell);
            case ATTACK -> attack(worldMap, from, targetCell);
        }
        this.hp -= turnCost;
        reduceReproductionCooldown();
        increaseAge();
    }

    public void move(WorldMap worldMap, Coordinates from, Coordinates to) {
        if (worldMap.isCellEmpty(to)) {
            worldMap.removeEntity(from);
            worldMap.putEntity(this, to);
        }
    }

    public void eat(WorldMap worldMap, Coordinates from, Coordinates targetCell) {
        Entity food = worldMap.getEntity(targetCell);
        if (food instanceof Edible edible) {
            this.hp = Math.min(this.maxHp, this.hp + edible.getNutritionValue());
        }
        worldMap.removeEntity(targetCell);
        move(worldMap, from, targetCell);
    }

    public void attack(WorldMap worldMap, Coordinates from, Coordinates targetCell) {
        Entity victim = worldMap.getEntity(targetCell);
        if (attackPower > 0 && victim instanceof Creature targetCreature) {
            targetCreature.takeDamage(this.attackPower);
            if (!targetCreature.isAlive()) {
                if (targetCreature instanceof Edible edible) {
                    this.hp = Math.min(this.maxHp, this.hp + edible.getNutritionValue());
                }
                worldMap.removeEntity(targetCell);
                move(worldMap, from, targetCell);
            }
        }
    }

    public void takeDamage(int damage) {
        this.hp -= damage;
        if (this.hp < 0) {
            this.hp = 0;
        }
    }

    public boolean isAlive() {
        return this.hp > 0 && this.age < maxAge;
    }

    public void increaseAge() {
        if (this.age < this.maxAge) {
            age++;
        }
    }

    public int getViewDistance() {
        return viewDistance;
    }

    public int getSpeed() {
        return speed;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public boolean isReadyToReproduce() {
        return (this.hp >= this.reproductionHpThreshold) && (this.currentReproductionCooldown == 0);
    }

    public void spendEnergyForReproduction() {
        this.hp -= this.birthCost;
        this.currentReproductionCooldown = defaultReproductionCooldown;
    }

    public void reduceReproductionCooldown() {
        if (this.currentReproductionCooldown > 0) {
            this.currentReproductionCooldown--;
        }
    }

    protected int generateMaxAge(int min, int max) {
        return ThreadLocalRandom.current().nextInt(min, max + 1);
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return String.format("%s №%d: [Здоровье: %d/%d] | [Возраст: %d/%d] | [Кулдаун: %d/%d] ",
                this.getType(), this.getId(), this.hp, this.maxHp, this.age, this.maxAge,
                this.currentReproductionCooldown, this.defaultReproductionCooldown);
    }
}