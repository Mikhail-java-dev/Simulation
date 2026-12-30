package ru.mikhail.simulation;

import static ru.mikhail.simulation.SimulationConfig.DEFAULT_MAP_HEIGHT;
import static ru.mikhail.simulation.SimulationConfig.DEFAULT_MAP_WIDTH;

public class LaunchConfig {
    private int mapWidth = DEFAULT_MAP_WIDTH;
    private int mapHeight = DEFAULT_MAP_HEIGHT;
    private boolean detailedLogs = true;

    public int getMapWidth() {
        return mapWidth;
    }

    public void setMapWidth(int mapWidth) {
        this.mapWidth = mapWidth;
    }

    public int getMapHeight() {
        return mapHeight;
    }

    public void setMapHeight(int mapHeight) {
        this.mapHeight = mapHeight;
    }

    public boolean isDetailedLogs() {
        return detailedLogs;
    }

    public void setDetailedLogs(boolean detailedLogs) {
        this.detailedLogs = detailedLogs;
    }
}
