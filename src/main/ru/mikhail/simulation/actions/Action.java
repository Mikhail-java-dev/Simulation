package ru.mikhail.simulation.actions;

import ru.mikhail.simulation.map.WorldMap;

public interface Action {
    void execute(WorldMap worldMap);
}
