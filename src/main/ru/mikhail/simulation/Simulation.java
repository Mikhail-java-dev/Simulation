package ru.mikhail.simulation;

import ru.mikhail.simulation.actions.*;
import ru.mikhail.simulation.entities.Creature;
import ru.mikhail.simulation.map.WorldMap;
import ru.mikhail.simulation.map.WorldMapUtils;
import ru.mikhail.simulation.view.Renderer;

import java.util.List;

import static ru.mikhail.simulation.SimulationConfig.TURN_DELAY_MS;

public final class Simulation implements Runnable {
    private final WorldMap worldMap;
    private final Renderer renderer;
    private final List<Action> initActions;
    private final List<Action> turnActions;
    private int turnCount = 0;
    private final Object pauseLock = new Object();
    private volatile boolean isRunning = false;
    private volatile boolean isPaused = false;

    public Simulation(WorldMap worldMap, Renderer renderer,
                      List<Action> initActions, List<Action> turnActions) {
        this.worldMap = worldMap;
        this.renderer = renderer;
        this.initActions = List.copyOf(initActions);
        ;
        this.turnActions = List.copyOf(turnActions);
        ;
    }

    @Override
    public void run() {

        //1. Создаем мир
        for (Action action : initActions) {
            action.execute(worldMap);
        }
        renderer.renderInitMessage();
        renderer.renderCurrentTurn(worldMap, turnCount);
        isRunning = true;


        //2. "Игровой" цикл
        while (isRunning) {
            try {
                checkPause();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                isRunning = false;
            }
            if (!isRunning) {
                break;
            }
            nextTurn();
            if (!isAnyoneAlive()) {
                renderer.renderFinalMessage(turnCount);
                isRunning = false;
                break;
            }
            try {
                Thread.sleep(TURN_DELAY_MS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                isRunning = false;
            }
        }
        if (isAnyoneAlive()) {
            renderer.renderQuitMessage();
        }
    }

    private void nextTurn() {
        turnCount++;
        for (Action action : turnActions) {
            action.execute(worldMap);
        }
        renderer.renderCurrentTurn(worldMap, turnCount);
    }

    private boolean isAnyoneAlive() {
        List<Creature> creatures = WorldMapUtils.getEntitiesOfType(worldMap, Creature.class);
        return !creatures.isEmpty();
    }

    private void checkPause() throws InterruptedException {
        synchronized (pauseLock) {
            while (isPaused && isRunning) {
                renderer.renderPauseMessage();
                pauseLock.wait();
            }
        }
    }

    public void togglePause() {
        synchronized (pauseLock) {
            if (!isPaused) {
                isPaused = true;
            } else {
                resume();
            }
        }
    }

    private void resume() {
        synchronized (pauseLock) {
            isPaused = false;
            pauseLock.notifyAll();
        }
    }

    public void stop() {
        isRunning = false;
        resume();
    }
}

