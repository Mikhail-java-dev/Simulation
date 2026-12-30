package ru.mikhail.simulation.entities;

import ru.mikhail.simulation.factory.EntityType;

public final class Rock extends Entity {

    @Override
    public EntityType getType() {
        return EntityType.ROCK;
    }
}
