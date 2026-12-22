package inputListener;

import map.Simulation;

import java.util.Scanner;

public class InputListener {

    private final Simulation simulation;

    public InputListener(Simulation simulation) {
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
            String input = scanner.nextLine();
            if (input.equals("q")) {
                simulation.stop();
                break;
            } else if (input.equals("p")) {
                simulation.pause();
            } else if (input.equals("r")) {
                simulation.resume();
            }
        }
    }
}