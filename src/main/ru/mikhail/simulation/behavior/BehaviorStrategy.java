package ru.mikhail.simulation.behavior;

import ru.mikhail.simulation.entities.Creature;
import ru.mikhail.simulation.map.WorldMap;

public interface BehaviorStrategy {
    Decision makeDecision(WorldMap worldMap, Creature creature);
}
