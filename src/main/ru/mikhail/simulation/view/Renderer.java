package ru.mikhail.simulation.view;

import ru.mikhail.simulation.map.WorldMap;

public interface Renderer {
    void renderMap(WorldMap map);

    void renderInitMessage();

    void renderCurrentTurn(WorldMap worldMap, int turnCount);

    void renderFinalMessage(int turnCount);

    void renderQuitMessage();

    void renderAvailableCommands();

    void renderPauseMessage();

    void renderCreaturesStatus(WorldMap map);

    void renderLegend();
}