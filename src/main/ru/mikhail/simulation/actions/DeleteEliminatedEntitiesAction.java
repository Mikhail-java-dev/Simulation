package ru.mikhail.simulation.actions;

import ru.mikhail.simulation.entities.Coordinates;
import ru.mikhail.simulation.entities.Creature;
import ru.mikhail.simulation.map.WorldMap;
import ru.mikhail.simulation.map.WorldMapUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DeleteEliminatedEntitiesAction implements Action {
    @Override
    public void execute(WorldMap worldMap) {
        List<Creature> creatures = WorldMapUtils.getEntitiesOfType(worldMap, Creature.class);
        for (Creature creature : creatures) {
            if (!creature.isAlive()) {
                Optional<Coordinates> coordinates = worldMap.findCoordinatesForEntity(creature);
                if (coordinates.isPresent()) {
                    worldMap.removeEntity(coordinates.get());
                }
            }
        }
    }
}
