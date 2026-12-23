package inputListener;

import map.Simulation;

import java.util.Locale;
import java.util.Scanner;

public class SimulationController {

    private final Simulation simulation;

    public SimulationController(Simulation simulation) {
        this.simulation = simulation;
    }

    public void start() {
        Thread thread = new Thread(this::listen);
        thread.setDaemon(true);
        thread.start();
    }

    private void listen() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            String input = scanner.nextLine().toLowerCase(Locale.ROOT).trim();
            if (input.equals("q")) {
                simulation.stop();
                break;
            } else if (input.equals("p")) {
                simulation.pause();
            } else if (input.equals("r")) {
                simulation.resume();
            } else if (input.equals("t")) {
                simulation.step();
            }

        }
    }
}