package ru.mikhail.simulation.pathfinding;

import ru.mikhail.simulation.entities.Coordinates;
import ru.mikhail.simulation.map.WorldMap;

import java.util.*;

public final class BFSPathFinder implements PathFinder {

    private static final int[][] OFFSETS = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};

    private List<Coordinates> restorePath(Coordinates target, Map<Coordinates, Coordinates> breadCrumps) {
        List<Coordinates> path = new ArrayList<>();
        Coordinates current = target;
        while (current != null) {
            path.add(current);
            current = breadCrumps.get(current);
        }
        Collections.reverse(path);
        if (!path.isEmpty()) {
            path.remove(0);
        }
        return path;
    }

    @Override
    public List<Coordinates> findShortestPath(WorldMap worldMap,
                                              Coordinates start, Coordinates target) {
        Queue<Coordinates> cellsToAnalyze = new ArrayDeque<>();
        Set<Coordinates> visitedCells = new HashSet<>();
        Map<Coordinates, Coordinates> breadCrumps = new HashMap<>();
        cellsToAnalyze.add(start);
        visitedCells.add(start);
        breadCrumps.put(start, null);
        while (!cellsToAnalyze.isEmpty()) {
            Coordinates coordinate = cellsToAnalyze.poll();
            for (int[] offset : OFFSETS) {
                int neighbourRow = coordinate.row() + offset[0];
                int neighbourColumn = coordinate.column() + offset[1];
                if (worldMap.isCellWithin(neighbourRow, neighbourColumn)) {
                    Coordinates neighbour = new Coordinates(neighbourRow, neighbourColumn);
                    if (neighbour.equals(target)) {
                        breadCrumps.put(neighbour, coordinate);
                        return restorePath(target, breadCrumps);
                    } else {
                        if ((worldMap.isCellEmpty(neighbour)) && (!visitedCells.contains(neighbour))) {
                            cellsToAnalyze.add(neighbour);
                            visitedCells.add(neighbour);
                            breadCrumps.put(neighbour, coordinate);
                        }
                    }
                }
            }
        }
        return Collections.emptyList();
    }
}


