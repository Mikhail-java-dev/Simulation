package ru.mikhail.simulation.entities;

import ru.mikhail.simulation.factory.EntityType;

import static ru.mikhail.simulation.SimulationConfig.GRASS_BASIC_NUTR_VALUE;
import static ru.mikhail.simulation.SimulationConfig.GRASS_MAX_NUTR_VALUE;

public final class Grass extends EdiblePlant implements Edible, Growable {

    public Grass() {
        super(GRASS_BASIC_NUTR_VALUE, GRASS_MAX_NUTR_VALUE);
    }

    @Override
    public EntityType getType() {
        return EntityType.GRASS;
    }


}
