package ru.mikhail.simulation.behavior;

import ru.mikhail.simulation.pathfinding.PathFinder;
import ru.mikhail.simulation.entities.*;

import java.util.Comparator;
import java.util.Set;

public class OmnivoreStrategy extends BaseStrategy {

    private static final Set<Class<? extends Entity>> OMNIVORE_THREATS = Set.of();
    private static final double GRASS_HP_RATIO_THRESHOLD = 0.3;
    private static final int BERRIES_PRIORITY = 100;
    private static final int MEAT_PRIORITY = 50;
    private static final int GRASS_PRIORITY = 10;

    public OmnivoreStrategy(Set<Class<? extends Entity>> foodTypes, PathFinder pathFinder) {
        super(foodTypes, OMNIVORE_THREATS, pathFinder);
    }

    @Override
    protected boolean isFood(Entity entity, Creature creature) {
        if (!super.isFood(entity, creature)) {
            return false;
        }
        if (entity instanceof Grass) {
            return creature.getHp() < (creature.getMaxHp() * GRASS_HP_RATIO_THRESHOLD);
        }
        return true;
    }

    @Override
    protected Comparator<FoodCandidate> getFoodComparator(Creature creature) {
        return Comparator.comparingInt((FoodCandidate cand) -> evaluateFoodPriority(cand.entity())).
                thenComparingInt(cand -> getNutrition(cand.entity()));
    }

    protected int evaluateFoodPriority(Entity food) {
        if (food instanceof Berries) {
            return BERRIES_PRIORITY; //ягоды - как любимое лакомство
        } else if (food instanceof Meat) {
            return MEAT_PRIORITY; //мясо, за которым придется побегать
        } else if (food instanceof Grass) {
            return GRASS_PRIORITY; //трава - на крайний случай
        } else {
            return 0;
        }

    }
}
