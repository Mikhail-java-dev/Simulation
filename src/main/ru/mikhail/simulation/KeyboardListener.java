package ru.mikhail.simulation;


import ru.mikhail.simulation.view.Renderer;

import java.util.Scanner;

public class KeyboardListener implements Runnable {
    Simulation simulation;
    Renderer renderer;

    public KeyboardListener(Simulation simulation, Renderer renderer) {
        this.simulation = simulation;
        this.renderer = renderer;
    }

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);
        renderer.renderAvailableCommands();
        while (true) {
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("p")) {
                simulation.togglePause();
            }
            if (input.equals("q")) {
                simulation.stop();
                break;
            }
        }
    }
}



