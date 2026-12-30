package ru.mikhail.simulation;

import ru.mikhail.simulation.actions.*;
import ru.mikhail.simulation.factory.EntityFactory;
import ru.mikhail.simulation.map.WorldMap;
import ru.mikhail.simulation.pathfinding.BFSPathFinder;
import ru.mikhail.simulation.pathfinding.PathFinder;
import ru.mikhail.simulation.view.MinimalisticConsoleRenderer;
import ru.mikhail.simulation.view.Renderer;

import java.util.List;

import static ru.mikhail.simulation.SimulationConfig.*;

public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        LaunchConfig settings = new LaunchConfig();
        Renderer renderer = new MinimalisticConsoleRenderer(settings);
        InputHandler inputHandler = new InputHandler();
        ConsoleMenu menu = new ConsoleMenu(renderer, settings, inputHandler);
        if (menu.start() == false) {
            return;
        }

        WorldMap worldMap = new WorldMap(settings.getMapWidth(), settings.getMapHeight());
        PathFinder pathFinder = new BFSPathFinder();
        EntityFactory factory = new EntityFactory(pathFinder);
        List<Action> initActions = List.of(new PopulateWorldAction(INIT_ENTITIES_DENSITY_FOREST, factory));
        List<Action> turnActions = List.of(
                new MoveTurnAction(),
                new DeleteEliminatedEntitiesAction(),
                new ReproduceAction(factory),
                new GrowTurnAction(),
                new RegenerateResourcesAction(MIN_ENTITIES_RATIO_FOREST, factory, worldMap.getSize())
        );
        Simulation simulation = new Simulation(worldMap, renderer, initActions, turnActions);
        KeyboardListener keyboardListener = new KeyboardListener(simulation, renderer);
        Thread inputThread = new Thread(keyboardListener);
        inputThread.setDaemon(true);
        inputThread.start();
        simulation.run();
    }
}

