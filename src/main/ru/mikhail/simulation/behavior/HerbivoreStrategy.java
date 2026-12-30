package ru.mikhail.simulation.behavior;

import ru.mikhail.simulation.pathfinding.PathFinder;
import ru.mikhail.simulation.entities.*;

import java.util.*;

public class HerbivoreStrategy extends BaseStrategy {

    private static final Set<Class<? extends Entity>> DEFAULT_THREATS = Set.of(Wolf.class, Bear.class);


    public HerbivoreStrategy(Set<Class<? extends Entity>> foodTypes, PathFinder pathFinder) {
        super(foodTypes, DEFAULT_THREATS, pathFinder);
    }
}












