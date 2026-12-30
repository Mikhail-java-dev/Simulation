package ru.mikhail.simulation.map;

import java.util.List;

public final class WorldMapUtils {
    private WorldMapUtils() {
    }

    public static <T> List<T> getEntitiesOfType(WorldMap worldMap, Class<T> type) {
        return worldMap.getAllEntities().stream()
                .filter(type::isInstance)
                .map(type::cast)
                .toList();

    }

}
