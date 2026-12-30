package ru.mikhail.simulation.pathfinding;

import ru.mikhail.simulation.entities.Coordinates;
import ru.mikhail.simulation.map.WorldMap;

import java.util.List;

public interface PathFinder {
    List<Coordinates> findShortestPath(WorldMap worldMap,
                                       Coordinates start, Coordinates target);
}
