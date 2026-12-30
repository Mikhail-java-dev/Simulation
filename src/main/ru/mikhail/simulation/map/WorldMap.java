package ru.mikhail.simulation.map;

import ru.mikhail.simulation.entities.*;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class WorldMap {
    private static final int[][] SHIFTS_FOR_4_CELLS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    private static final int[][] SHIFTS_FOR_8_CELLS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}, {-1, -1}, {1, 1}, {1, -1}, {-1, 1}};

    private final int width;
    private final int height;
    private final Map<Coordinates, Entity> map;

    public WorldMap(int width, int height) {
        this.width = width;
        this.height = height;
        this.map = new HashMap<>();
    }


    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getSize() {
        return width * height;
    }

    public boolean isCellWithin(Coordinates coordinates) {
        return ((coordinates.row() >= 0) && (coordinates.row() < height))
                && ((coordinates.column() >= 0) && (coordinates.column() < width));
    }

    public boolean isCellWithin(int row, int column) {
        return ((row >= 0) && (row < height))
                && ((column >= 0) && (column < width));
    }

    public boolean isCellEmpty(Coordinates coordinates) {
        validateCoordinates(coordinates);
        return !map.containsKey(coordinates);
    }

    public List<Coordinates> getVisibleCoordinates(Coordinates creatureCoordinates, int viewDistance) {
        List<Coordinates> visibleCoordinates = new ArrayList<>();
        int x = creatureCoordinates.column();
        int y = creatureCoordinates.row();
        for (int row = (y - viewDistance); row <= (y + viewDistance); row++) {
            for (int column = (x - viewDistance); column <= (x + viewDistance); column++) {
                if (row == y && column == x) {
                    continue;
                }
                if (isCellWithin(row, column)) {
                    Coordinates tempCoordinate = new Coordinates(row, column);
                    visibleCoordinates.add(tempCoordinate);
                }
            }
        }
        return visibleCoordinates;
    }

    public List<Coordinates> getFourNeighbourCoordinates(Coordinates coordinates) {
        return getNeighbours(coordinates, SHIFTS_FOR_4_CELLS);
    }

    public List<Coordinates> getEightNeighbourCoordinates(Coordinates coordinates) {
        return getNeighbours(coordinates, SHIFTS_FOR_8_CELLS);
    }

    private List<Coordinates> getNeighbours(Coordinates coordinates, int[][] shifts) {
        List<Coordinates> neighbourCoordinates = new ArrayList<>();
        for (int[] dir : shifts) {
            int neighbourRow = coordinates.row() + dir[0];
            int neighbourColumn = coordinates.column() + dir[1];
            if (isCellWithin(neighbourRow, neighbourColumn)) {
                Coordinates neighbourCell = new Coordinates(neighbourRow, neighbourColumn);
                neighbourCoordinates.add(neighbourCell);
            }
        }
        return neighbourCoordinates;
    }

    public Collection<Entity> getAllEntities() {
        return List.copyOf(map.values());
    }

    public Optional<Coordinates> findCoordinatesForEntity(Entity entity) {
        for (Map.Entry<Coordinates, Entity> entry : map.entrySet()) {
            if (entry.getValue().equals(entity)) {
                return Optional.of(entry.getKey());
            }
        }
        return Optional.empty();
    }

    private void validateCoordinates(Coordinates coordinates) {
        if (coordinates == null) {
            throw new IllegalArgumentException("Using null is not allowed");
        }
        if (!isCellWithin(coordinates)) {
            throw new IllegalArgumentException("Coordinates are out of current map: " + coordinates);
        }
    }

    public Optional<Coordinates> getRandomEmptyCell() {
        int maxAttempts = 30;
        for (int i = 0; i < maxAttempts; i++) {
            int randomColumn = ThreadLocalRandom.current().nextInt(this.width);
            int randomRow = ThreadLocalRandom.current().nextInt(this.height);
            Coordinates candidate = new Coordinates(randomRow, randomColumn);
            if (!map.containsKey(candidate)) {
                return Optional.of(candidate);
            }
        }
        return Optional.empty();
    }

    public Entity getEntity(Coordinates coordinates) {
        return map.get(coordinates);
    }

    public void putEntity(Entity entity, Coordinates coordinates) {
        validateCoordinates(coordinates);
        Objects.requireNonNull(entity, "Entity must not be null");
        map.put(coordinates, entity);
    }

    public void removeEntity(Coordinates coordinates) {
        validateCoordinates(coordinates);
        map.remove(coordinates);
    }
}
