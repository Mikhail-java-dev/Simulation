package ru.mikhail.simulation.view;

import ru.mikhail.simulation.LaunchConfig;
import ru.mikhail.simulation.entities.*;
import ru.mikhail.simulation.entities.Coordinates;
import ru.mikhail.simulation.factory.EntityType;
import ru.mikhail.simulation.map.WorldMap;
import ru.mikhail.simulation.map.WorldMapUtils;

import java.util.*;
import java.util.stream.Collectors;


public class MinimalisticConsoleRenderer implements Renderer {

    private final Map<Class<? extends Entity>, String> sprites = new HashMap<>();
    private final LaunchConfig config;
    private Map<EntityType, Long> previousTurnCounts = new EnumMap<>(EntityType.class);
    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";
    private static final String LIGHT_GRAY = "\u001B[37m";
    private static final String DARK_GRAY = "\u001B[90m";
    private static final String BROWN = "\033[38;5;94m";
    private static final String YELLOW = "\u001B[33m";


    public MinimalisticConsoleRenderer(LaunchConfig config) {
        this.config = config;
        sprites.put(Rock.class, DARK_GRAY + "▲" + RESET);
        sprites.put(Tree.class, GREEN + "♣" + RESET);
        sprites.put(Grass.class, GREEN + "▲" + RESET);
        sprites.put(Berries.class, RED + "♪" + RESET);
        sprites.put(Deer.class, YELLOW + "D" + RESET);
        sprites.put(Hare.class, LIGHT_GRAY + "H" + RESET);
        sprites.put(Wolf.class, DARK_GRAY + "W" + RESET);
        sprites.put(Bear.class, BROWN + "B" + RESET);
    }

    @Override
    public void renderMap(WorldMap worldMap) {
        for (int row = 0; row < worldMap.getHeight(); row++) {
            for (int column = 0; column < worldMap.getWidth(); column++) {
                Coordinates coordinates = new Coordinates(row, column);
                Entity entity = worldMap.getEntity(coordinates);
                if (entity == null) {
                    System.out.print("\u001B[90m· \u001B[0m");
                } else {
                    String sprite = sprites.get(entity.getClass());
                    System.out.print((sprite != null ? sprite : "?") + " ");
                }
            }
            System.out.println();
        }
        System.out.println();
        renderCreaturesStatus(worldMap);
    }

    @Override
    public void renderInitMessage() {
        System.out.println("Создаем мир!");
    }

    @Override
    public void renderCurrentTurn(WorldMap worldMap, int turnCount) {
        System.out.println("Ход № " + turnCount);
        renderMap(worldMap);
    }

    @Override
    public void renderFinalMessage(int turnCount) {
        System.out.println("Симуляция остановлена: на карте не осталось живых существ");
        System.out.println("Последний ход: " + turnCount);
    }

    @Override
    public void renderPauseMessage() {
        System.out.println("Симуляция поставлена на паузу. Чтобы продолжить моделирование, введите [p] еще раз");
    }

    @Override
    public void renderQuitMessage() {
        System.out.println("Нажата кнопка Q");
        System.out.println("Завершаем симуляцию");
    }

    @Override
    public void renderAvailableCommands() {
        System.out.println();
        System.out.println("Доступные команды: [p] - пауза/продолжение, [q] - выход");
        System.out.println();
    }

    @Override
    public void renderLegend() {
        System.out.println();
        System.out.println("ЛЕГЕНДА");
        System.out.println("Препятствия:");
        System.out.println(sprites.get(Rock.class) + " - камень");
        System.out.println(sprites.get(Tree.class) + " - дерево");
        System.out.println("Ресурсы:");
        System.out.println(sprites.get(Grass.class) + " - трава");
        System.out.println(sprites.get(Berries.class) + " - ягоды");
        System.out.println("Животные:");
        System.out.println(sprites.get(Hare.class) + " - заяц (hare)");
        System.out.println(sprites.get(Deer.class) + " - олень (deer)");
        System.out.println(sprites.get(Wolf.class) + " - волк (wolf)");
        System.out.println(sprites.get(Bear.class) + " - медведь (bear)");
    }

    public void renderCreaturesStatus(WorldMap worldMap) {
        List<Creature> creatures = WorldMapUtils.getEntitiesOfType(worldMap, Creature.class);
        if (config.isDetailedLogs()) {
            creatures.stream()
                    .sorted(Comparator.comparing(Creature::getType).thenComparingInt(Creature::getId))
                    .forEach(creature -> System.out.println(creature));
        }
        Map<EntityType, Long> currentTurnCounts = creatures.stream().
                collect(Collectors.groupingBy(Creature::getType, Collectors.counting()));

        Set<EntityType> activeTypes = new TreeSet<>(currentTurnCounts.keySet());
        if (previousTurnCounts != null) {
            activeTypes.addAll(previousTurnCounts.keySet());
        }
        System.out.print("ИТОГО: ");
        for (EntityType type : activeTypes) {
            long current = currentTurnCounts.getOrDefault(type, 0L);
            long previous = (previousTurnCounts != null) ? previousTurnCounts.getOrDefault(type, 0L) : current;
            long delta = current - previous;
            String color;
            String sign;
            if (delta > 0) {
                color = GREEN;
                sign = "+";
            } else if (delta < 0) {
                color = RED;
                sign = "";
            } else {
                color = DARK_GRAY;
                sign = "";
            }
            System.out.printf("%s: %d (%s%s%d%s) | ", type, current, color, sign, delta, RESET);
        }
        System.out.println();
        previousTurnCounts = currentTurnCounts;
        System.out.println();
    }

}
