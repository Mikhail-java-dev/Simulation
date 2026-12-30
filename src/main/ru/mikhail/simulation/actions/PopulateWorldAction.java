package ru.mikhail.simulation.actions;

import ru.mikhail.simulation.SimulationConfig;
import ru.mikhail.simulation.entities.Coordinates;
import ru.mikhail.simulation.entities.Entity;
import ru.mikhail.simulation.factory.EntityFactory;
import ru.mikhail.simulation.factory.EntityType;
import ru.mikhail.simulation.map.WorldMap;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PopulateWorldAction implements Action {
    private final Map<EntityType, Double> densitySettings;
    private final EntityFactory factory;

    public PopulateWorldAction(Map<EntityType, Double> densitySettings, EntityFactory factory) {
        this.densitySettings = densitySettings;
        this.factory = factory;
    }

    @Override
    public void execute(WorldMap worldMap) {
        Map<EntityType, Integer> quantities = calculateEntitiesQuantity(this.densitySettings, worldMap.getSize());
        for (EntityType type : SimulationConfig.SPAWN_ORDER) {
            if (quantities.containsKey(type)) {
                int quantity = quantities.get(type);
                EntitySpawner.spawnEntities(worldMap, factory, type, quantity);
                quantities.remove(type);
            }
        }
        //на всякий случай, если какую-то сущность забыли добавить в SPAWN_ORDER
        for (Map.Entry<EntityType, Integer> entry : quantities.entrySet()) {
            EntitySpawner.spawnEntities(worldMap, factory, entry.getKey(), entry.getValue());
        }
    }

    private Map<EntityType, Integer> calculateEntitiesQuantity
            (Map<EntityType, Double> densitySettings, int totalCells) {
        Map<EntityType, Integer> entitiesQuantity = new HashMap<>();
        for (Map.Entry<EntityType, Double> entry : densitySettings.entrySet()) {
            int quantity = (int) (entry.getValue() * totalCells);
            entitiesQuantity.put(entry.getKey(), quantity);
        }
        return entitiesQuantity;
    }
}
