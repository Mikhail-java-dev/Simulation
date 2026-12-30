package ru.mikhail.simulation.entities;

import ru.mikhail.simulation.behavior.BehaviorStrategy;
import ru.mikhail.simulation.factory.EntityType;

import static ru.mikhail.simulation.SimulationConfig.*;

public final class Hare extends Creature implements Meat {

    public Hare(BehaviorStrategy strategy) {
        super(HARE_INITIAL_HP, HARE_MAX_HP, HARE_ATTACK_POWER, HARE_SPEED, HARE_VIEW_DISTANCE, strategy,
                HARE_AGE_FROM, HARE_AGE_TO, HARE_MOVE_COST, HARE_REPR_THRESHOLD, HARE_REPR_COOLDOWN, HARE_BIRTH_COST);
    }

    @Override
    public EntityType getType() {
        return EntityType.HARE;
    }

    @Override
    public int getNutritionValue() {
        return HARE_BASIC_NUTR_VALUE + (this.hp / 2);
    }

}
