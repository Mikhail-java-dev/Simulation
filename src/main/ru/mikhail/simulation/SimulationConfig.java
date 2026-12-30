package ru.mikhail.simulation;

import ru.mikhail.simulation.entities.*;
import ru.mikhail.simulation.factory.EntityType;

import java.util.List;
import java.util.Map;
import java.util.Set;

public final class SimulationConfig {

    // параметры карты
    public static final int DEFAULT_MAP_WIDTH = 30;
    public static final int DEFAULT_MAP_HEIGHT = 10;
    public static final int MIN_MAP_WIDTH = 10;
    public static final int MAX_MAP_WIDTH = 100;
    public static final int MIN_MAP_HEIGHT = 10;
    public static final int MAX_MAP_HEIGHT = 50;

    // задержка между ходами в симуляции
    public static final int TURN_DELAY_MS = 1500;

    //питательная ценность растительных ресурсов (увеличивается с каждым ходом)
    public static final int GRASS_BASIC_NUTR_VALUE = 15;
    public static final int GRASS_MAX_NUTR_VALUE = 30;
    public static final int BERRIES_BASIC_NUTR_VALUE = 20;
    public static final int BERRIES_MAX_NUTR_VALUE = 40;

    //базовая питательная ценность животных
    public static final int HARE_BASIC_NUTR_VALUE = 20;
    public static final int DEER_BASIC_NUTR_VALUE = 50;

    //параметры скорости животных
    public static final int HARE_SPEED = 2;
    public static final int DEER_SPEED = 3;
    public static final int WOLF_SPEED = 3;
    public static final int BEAR_SPEED = 2;

    //дальность зрения животных
    public static final int HARE_VIEW_DISTANCE = 2;
    public static final int DEER_VIEW_DISTANCE = 3;
    public static final int WOLF_VIEW_DISTANCE = 3;
    public static final int BEAR_VIEW_DISTANCE = 3;

    //показатели здоровья животных
    public static final int HARE_INITIAL_HP = 30;
    public static final int HARE_MAX_HP = 70;
    public static final int DEER_INITIAL_HP = 90;
    public static final int DEER_MAX_HP = 180;
    public static final int WOLF_INITIAL_HP = 90;
    public static final int WOLF_MAX_HP = 150;
    public static final int BEAR_INITIAL_HP = 150;
    public static final int BEAR_MAX_HP = 250;

    //параметры метаболизма животных ("цена хода" в HP)
    public static final int HARE_MOVE_COST = 2;
    public static final int DEER_MOVE_COST = 2;
    public static final int WOLF_MOVE_COST = 3;
    public static final int BEAR_MOVE_COST = 6;

    //диапазоны возраста животных (кол-во ходов)
    public static final int HARE_AGE_FROM = 20;
    public static final int HARE_AGE_TO = 25;
    public static final int DEER_AGE_FROM = 35;
    public static final int DEER_AGE_TO = 40;
    public static final int WOLF_AGE_FROM = 50;
    public static final int WOLF_AGE_TO = 60;
    public static final int BEAR_AGE_FROM = 70;
    public static final int BEAR_AGE_TO = 80;

    //сила атаки животных
    public static final int HARE_ATTACK_POWER = 0;
    public static final int DEER_ATTACK_POWER = 0;
    public static final int WOLF_ATTACK_POWER = 50;
    public static final int BEAR_ATTACK_POWER = 65;

    //порог здоровья для возможного размножения животных
    public static final int HARE_REPR_THRESHOLD = 50;
    public static final int DEER_REPR_THRESHOLD = 100;
    public static final int WOLF_REPR_THRESHOLD = 130;
    public static final int BEAR_REPR_THRESHOLD = 180;

    //кулдаун на размножение животных (обратный отсчет количества ходов)
    //при достижении 0 животное может дать потомство)
    public static final int HARE_REPR_COOLDOWN = 8;
    public static final int DEER_REPR_COOLDOWN = 12;
    public static final int WOLF_REPR_COOLDOWN = 16;
    public static final int BEAR_REPR_COOLDOWN = 12;

    //затраты здоровья при репродукции
    public static final int BEAR_BIRTH_COST = 70;
    public static final int WOLF_BIRTH_COST = 70;
    public static final int HARE_BIRTH_COST = 35;
    public static final int DEER_BIRTH_COST = 54;

    //рацион разных животных
    public static final Set<Class<? extends Entity>> BEAR_DIET = Set.of(Hare.class, Deer.class, Grass.class, Berries.class);
    public static final Set<Class<? extends Entity>> WOLF_DIET = Set.of(Hare.class, Deer.class);
    public static final Set<Class<? extends Entity>> HARE_DIET = Set.of(Grass.class, Berries.class);
    public static final Set<Class<? extends Entity>> DEER_DIET = Set.of(Grass.class);


    //параметры первоначального заполнения карты для разных экосистем
    //экосистема "Лес"
    public static final Map<EntityType, Double> INIT_ENTITIES_DENSITY_FOREST = Map.of(
            EntityType.ROCK, 0.03,
            EntityType.TREE, 0.08,
            EntityType.GRASS, 0.12,
            EntityType.BERRIES, 0.025,
            EntityType.HARE, 0.05,
            EntityType.DEER, 0.018,
            EntityType.WOLF, 0.01,
            EntityType.BEAR, 0.006
    );

    //порядок заполнения мира сущностями
    public static final List<EntityType> SPAWN_ORDER = List.of(
            EntityType.ROCK,
            EntityType.TREE,
            EntityType.GRASS,
            EntityType.BERRIES,
            EntityType.HARE,
            EntityType.DEER,
            EntityType.WOLF,
            EntityType.BEAR
    );

    //требования к минимальному количеству возобновляемых ресурсов на карте (плотность) для разных экосистем
    //экосистема "Лес"
    public static final Map<EntityType, Double> MIN_ENTITIES_RATIO_FOREST = Map.of(
            EntityType.GRASS, 0.1,
            EntityType.BERRIES, 0.025
    );

    private SimulationConfig() {
    }
}
