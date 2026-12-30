package ru.mikhail.simulation.entities;

import ru.mikhail.simulation.behavior.BehaviorStrategy;
import ru.mikhail.simulation.factory.EntityType;

import static ru.mikhail.simulation.SimulationConfig.*;

public final class Deer extends Creature implements Meat {

    public Deer(BehaviorStrategy strategy) {
        super(DEER_INITIAL_HP, DEER_MAX_HP, DEER_ATTACK_POWER, DEER_SPEED, DEER_VIEW_DISTANCE, strategy,
                DEER_AGE_FROM, DEER_AGE_TO, DEER_MOVE_COST, DEER_REPR_THRESHOLD, DEER_REPR_COOLDOWN, DEER_BIRTH_COST);
    }

    @Override
    public EntityType getType() {
        return EntityType.DEER;
    }

    @Override
    public int getNutritionValue() {
        return DEER_BASIC_NUTR_VALUE + (this.hp / 2);
    }

}
