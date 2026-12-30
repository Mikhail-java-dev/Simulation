package ru.mikhail.simulation.actions;

import ru.mikhail.simulation.entities.Coordinates;
import ru.mikhail.simulation.entities.Entity;
import ru.mikhail.simulation.factory.EntityFactory;
import ru.mikhail.simulation.factory.EntityType;
import ru.mikhail.simulation.map.WorldMap;

import java.util.List;
import java.util.Optional;

public final class EntitySpawner {

    private static final int MAX_ATTEMPTS = 10;

    private EntitySpawner() {
    }

    static void spawnEntities(WorldMap worldMap, EntityFactory factory, EntityType type, int count) {
        for (int i = 0; i < count; i++) {
            Optional<Coordinates> targetCell = getDistantRandomEmptyCell(worldMap, type);
            if (targetCell.isEmpty()) {
                // Если карта забита и чистых клеток нет — прерываемся
                break;
            }
            Entity entity = factory.createEntity(type);
            worldMap.putEntity(entity, targetCell.get());
        }
    }

    private static Optional<Coordinates> getDistantRandomEmptyCell(WorldMap worldMap, EntityType targetType) {
        Coordinates fallbackCoordinate = null;
        for (int i = 0; i < MAX_ATTEMPTS; i++) {
            Optional<Coordinates> potentialCell = worldMap.getRandomEmptyCell();
            if (potentialCell.isEmpty()) {
                return Optional.empty();
            }
            Coordinates candidate = potentialCell.get();
            if (fallbackCoordinate == null) {
                fallbackCoordinate = candidate;
            }
            boolean hasSameClassNeighbours = false;
            List<Coordinates> neighbours = worldMap.getEightNeighbourCoordinates(candidate);
            for (Coordinates c : neighbours) {
                Entity entity = worldMap.getEntity(c);
                if ((entity != null) && (entity.getType() == targetType)) {
                    hasSameClassNeighbours = true;
                    break;
                }
            }
            if (!hasSameClassNeighbours) {
                return Optional.of(candidate);
            }
        }
        return Optional.ofNullable(fallbackCoordinate);
    }
}
