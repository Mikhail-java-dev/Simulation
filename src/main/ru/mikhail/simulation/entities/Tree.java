package ru.mikhail.simulation.entities;

import ru.mikhail.simulation.factory.EntityType;

public final class Tree extends Entity {
    @Override
    public EntityType getType() {
        return EntityType.TREE;
    }
}
