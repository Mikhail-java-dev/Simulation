package ru.mikhail.simulation.actions;

import ru.mikhail.simulation.entities.Coordinates;
import ru.mikhail.simulation.entities.Creature;
import ru.mikhail.simulation.map.WorldMap;
import ru.mikhail.simulation.map.WorldMapUtils;

import java.util.*;


public class MoveTurnAction implements Action {

    @Override
    public void execute(WorldMap worldMap) {
        List<Creature> activeCreatures = WorldMapUtils.getEntitiesOfType(worldMap, Creature.class);
        List<Creature> shufflable = new ArrayList<>(activeCreatures);
        Collections.shuffle(shufflable);

        for (Creature creature : shufflable) {
            Optional<Coordinates> from = worldMap.findCoordinatesForEntity(creature);
            if (from.isEmpty()) {
                continue;
            }
            creature.makeMove(worldMap, from.get());
        }
    }
}
