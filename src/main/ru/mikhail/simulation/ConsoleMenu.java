package ru.mikhail.simulation;

import ru.mikhail.simulation.view.Renderer;

import static ru.mikhail.simulation.SimulationConfig.*;

public class ConsoleMenu {
    private static final String HEADER = """
               _____ _____ __  __ _    _ _            _______ _____ ____  _   _\s
              / ____|_   _|  \\/  | |  | | |        /\\|__   __|_   _/ __ \\| \\ | |
             | (___   | | | \\  / | |  | | |       /  \\  | |    | || |  | |  \\| |
              \\___ \\  | | | |\\/| | |  | | |      / /\\ \\ | |    | || |  | | . ` |
              ____) |_| |_| |  | | |__| | |____ / ____ \\| |   _| || |__| | |\\  |
             |_____/|_____|_|  |_|\\____/|______/_/    \\_\\_|  |_____\\____/|_| \\_|
            """;
    private final Renderer renderer;
    private final LaunchConfig settings;
    private final InputHandler inputHandler;

    public ConsoleMenu(Renderer renderer, LaunchConfig settings, InputHandler inputHandler) {
        this.renderer = renderer;
        this.settings = settings;
        this.inputHandler = inputHandler;
    }

    public boolean start() {
        pringHeader();
        while (true) {
            printMainMenu();
            int input = inputHandler.enterNumberInRange(1, 5);
            switch (input) {
                case 1 -> {
                    return true;
                }
                case 2 -> changeMapSize();
                case 3 -> renderer.renderLegend();
                case 4 -> settings.setDetailedLogs(!settings.isDetailedLogs());
                case 5 -> {
                    return false;
                }
            }
        }
    }

    private void pringHeader() {
        System.out.println(HEADER);
    }

    private void printMainMenu() {
        System.out.println();
        System.out.println("1. Запустить симуляцию (экосистема \"Лес\", карта: " + settings.getMapWidth() + "x" + settings.getMapHeight() + ")");
        System.out.println("2. Изменить размеры карты");
        System.out.println("3. Посмотреть легенду");
        if (settings.isDetailedLogs()) {
            System.out.println("4. Свернуть логи");
        } else {
            System.out.println("4. Включить логи");
        }
        System.out.println("5. Выход из программы");
        System.out.println();
    }

    private void changeMapSize() {
        System.out.printf("Введите ширину карты (от %d до %d):%n", MIN_MAP_WIDTH, MAX_MAP_WIDTH);
        settings.setMapWidth(inputHandler.enterNumberInRange(MIN_MAP_WIDTH, MAX_MAP_WIDTH));
        System.out.printf("Введите высоту карты (от %d до %d):%n", MIN_MAP_HEIGHT, MAX_MAP_HEIGHT);
        settings.setMapHeight(inputHandler.enterNumberInRange(MIN_MAP_HEIGHT, MAX_MAP_HEIGHT));
    }
}
