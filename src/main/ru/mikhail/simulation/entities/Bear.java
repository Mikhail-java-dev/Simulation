package ru.mikhail.simulation.entities;

import ru.mikhail.simulation.behavior.BehaviorStrategy;
import ru.mikhail.simulation.factory.EntityType;

import static ru.mikhail.simulation.SimulationConfig.*;

public final class Bear extends Creature {

    public Bear(BehaviorStrategy behaviorStrategy) {
        super(BEAR_INITIAL_HP, BEAR_MAX_HP, BEAR_ATTACK_POWER, BEAR_SPEED, BEAR_VIEW_DISTANCE, behaviorStrategy,
                BEAR_AGE_FROM, BEAR_AGE_TO, BEAR_MOVE_COST, BEAR_REPR_THRESHOLD, BEAR_REPR_COOLDOWN, BEAR_BIRTH_COST);
    }

    @Override
    public EntityType getType() {
        return EntityType.BEAR;
    }
}
