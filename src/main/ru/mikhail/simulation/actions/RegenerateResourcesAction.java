package ru.mikhail.simulation.actions;

import ru.mikhail.simulation.entities.Coordinates;
import ru.mikhail.simulation.entities.Entity;
import ru.mikhail.simulation.factory.EntityFactory;
import ru.mikhail.simulation.factory.EntityType;
import ru.mikhail.simulation.map.WorldMap;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class RegenerateResourcesAction implements Action {
    private final Map<EntityType, Integer> entitiesReference;
    private final EntityFactory factory;

    public RegenerateResourcesAction(Map<EntityType, Double> minEntitiesRatio, EntityFactory factory, int mapSize) {
        this.factory = factory;
        this.entitiesReference = getEntitiesReference(minEntitiesRatio, mapSize);
    }

    @Override
    public void execute(WorldMap worldMap) {
        Map<EntityType, Integer> currentCounts = new EnumMap<>(EntityType.class);
        for (Entity entity : worldMap.getAllEntities()) {
            EntityType type = entity.getType();
            currentCounts.put(type, currentCounts.getOrDefault(type, 0) + 1);
        }

        for (Map.Entry<EntityType, Integer> entry : entitiesReference.entrySet()) {
            EntityType type = entry.getKey();
            int required = entry.getValue();
            int actual = currentCounts.getOrDefault(type, 0);
            int difference = required - actual;
            if (difference > 0) {
                EntitySpawner.spawnEntities(worldMap, factory, type, difference);
            }
        }
    }

    private static Map<EntityType, Integer> getEntitiesReference(Map<EntityType, Double> ratios, int currentMapSize) {
        Map<EntityType, Integer> referenceMap = new EnumMap<>(EntityType.class);
        for (Map.Entry<EntityType, Double> entry : ratios.entrySet()) {
            int requiredQuantity = (int) Math.ceil(currentMapSize * entry.getValue());
            referenceMap.put(entry.getKey(), requiredQuantity);
        }
        return referenceMap;
    }
}
