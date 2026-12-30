package ru.mikhail.simulation.entities;

import ru.mikhail.simulation.behavior.BehaviorStrategy;
import ru.mikhail.simulation.factory.EntityType;

import static ru.mikhail.simulation.SimulationConfig.*;

public final class Wolf extends Creature {
    public Wolf(BehaviorStrategy behaviorStrategy) {
        super(WOLF_INITIAL_HP, WOLF_MAX_HP, WOLF_ATTACK_POWER, WOLF_SPEED, WOLF_VIEW_DISTANCE, behaviorStrategy,
                WOLF_AGE_FROM, WOLF_AGE_TO, WOLF_MOVE_COST, WOLF_REPR_THRESHOLD, WOLF_REPR_COOLDOWN, WOLF_BIRTH_COST);
    }

    @Override
    public EntityType getType() {
        return EntityType.WOLF;
    }
}
