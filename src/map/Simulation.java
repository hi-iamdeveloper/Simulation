package map;

import actions.Action;
import actions.GrowGrassAction;
import actions.MoveCreaturesAction;

import java.util.ArrayList;
import java.util.List;

public class Simulation {

    private static final int TURN_DELAY_MS = 5000;

    private final SimulationMap map;
    private final Renderer renderer;
    private final List<Action> turnActions;
    private int turn;
    private volatile boolean running = true;

    public Simulation(int width, int height) {
        this.map = new SimulationMap(width, height);
        this.renderer = new Renderer();
        this.turnActions = new ArrayList<>();
        this.turnActions.add(new MoveCreaturesAction());
        this.turnActions.add(new GrowGrassAction());
        this.turn = 0;
    }

    public SimulationMap getMap() {
        return map;
    }

    public void stop() {
        running = false;
    }

    public void start() {
        while (running) {
            nextTurn();
            try {
                Thread.sleep(TURN_DELAY_MS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println("Симуляция остановлена на ходу " + turn);
    }

    private void nextTurn() {
        clearScreen();
        renderer.render(map);
        System.out.println("Ход: " + turn);

        for (Action action : turnActions) {
            action.execute(map);
        }

        turn++;
    }

    private void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}