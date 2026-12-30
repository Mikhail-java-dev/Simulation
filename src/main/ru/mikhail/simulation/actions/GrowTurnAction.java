package ru.mikhail.simulation.actions;

import ru.mikhail.simulation.entities.Growable;
import ru.mikhail.simulation.map.WorldMap;
import ru.mikhail.simulation.map.WorldMapUtils;

import java.util.List;

public class GrowTurnAction implements Action {
    @Override
    public void execute(WorldMap worldMap) {
        List<Growable> allGrowingPlants = WorldMapUtils.getEntitiesOfType(worldMap, Growable.class);
        for (Growable growable : allGrowingPlants) {
            growable.startNextGrowthCycle();
        }
    }
}
