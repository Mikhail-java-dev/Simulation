package ru.mikhail.simulation.factory;

import ru.mikhail.simulation.behavior.BehaviorStrategy;
import ru.mikhail.simulation.pathfinding.PathFinder;
import ru.mikhail.simulation.behavior.HerbivoreStrategy;
import ru.mikhail.simulation.behavior.OmnivoreStrategy;
import ru.mikhail.simulation.behavior.PredatorStrategy;
import ru.mikhail.simulation.entities.*;

import static ru.mikhail.simulation.SimulationConfig.*;

public class EntityFactory {
    private final BehaviorStrategy hareStrategy;
    private final BehaviorStrategy deerStrategy;
    private final BehaviorStrategy wolfStrategy;
    private final BehaviorStrategy bearStrategy;

    public EntityFactory(PathFinder pathFinder) {
        this.hareStrategy = new HerbivoreStrategy(HARE_DIET, pathFinder);
        this.deerStrategy = new HerbivoreStrategy(DEER_DIET, pathFinder);
        this.wolfStrategy = new PredatorStrategy(WOLF_DIET, pathFinder);
        this.bearStrategy = new OmnivoreStrategy(BEAR_DIET, pathFinder);
    }

    public Entity createEntity(EntityType type) {
        Entity entity = switch (type) {
            case ROCK -> new Rock();
            case TREE -> new Tree();
            case GRASS -> new Grass();
            case BERRIES -> new Berries();
            case HARE -> new Hare(hareStrategy);
            case DEER -> new Deer(deerStrategy);
            case WOLF -> new Wolf(wolfStrategy);
            case BEAR -> new Bear(bearStrategy);
            default -> throw new IllegalArgumentException("This option is not allowed");
        };
        return entity;
    }
}
