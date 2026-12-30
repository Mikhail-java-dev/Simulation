package ru.mikhail.simulation.behavior;

import ru.mikhail.simulation.pathfinding.PathFinder;
import ru.mikhail.simulation.entities.*;

import java.util.Set;

public class PredatorStrategy extends BaseStrategy {

    private static final Set<Class<? extends Entity>> PREDATOR_THREATS = Set.of();

    public PredatorStrategy(Set<Class<? extends Entity>> foodTypes, PathFinder pathFinder) {
        super(foodTypes, PREDATOR_THREATS, pathFinder);
    }
}
