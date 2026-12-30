package ru.mikhail.simulation.entities;

import ru.mikhail.simulation.factory.EntityType;

import static ru.mikhail.simulation.SimulationConfig.*;

public final class Berries extends EdiblePlant implements Edible, Growable {

    public Berries() {
        super(BERRIES_BASIC_NUTR_VALUE, BERRIES_MAX_NUTR_VALUE);
    }

    @Override
    public EntityType getType() {
        return EntityType.BERRIES;
    }

}

