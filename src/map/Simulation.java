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
    private final List<Action> initActions;
    private final List<Action> turnActions;
    private int turn;
    private volatile boolean running = true;
    private volatile boolean paused = false;
    private volatile boolean stepRequested = false;

    public Simulation(SimulationMap map) {
        this.map = map;
        this.renderer = Renderer.getInstance();
        this.initActions = new ArrayList<>();
        this.turnActions = new ArrayList<>();
        this.turnActions.add(new MoveCreaturesAction());
        this.turnActions.add(new GrowGrassAction());
        this.turn = 0;
    }

    public void addInitAction(Action action) {
        initActions.add(action);
    }

    public void addTurnAction(Action action) {
        turnActions.add(action);
    }

    synchronized public void stop() {
        running = false;
        notifyAll();
        renderer.printMenu();
    }

    synchronized public void pause() {
        paused = true;
        System.out.println("Симуляция на паузе");
        renderer.printMenu();
    }

    synchronized public void resume() {
        paused = false;
        notifyAll();
        renderer.printMenu();
    }

    synchronized public void step() {
        paused = true;
        stepRequested = true;
        notifyAll();
        renderer.printMenu();
    }

    public void start() {
        runInitActions();

        while (running) {

            if (!canProceed()) {
                break;
            }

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

    private synchronized boolean canProceed() {
        while (paused && running && !stepRequested) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.err.println("thread has been interrupted");
                e.printStackTrace();
                Thread.currentThread().interrupt();
                return false;
            }
        }

        stepRequested = false;
        return running;

    }

    private void runInitActions() {
        for (Action action : initActions) {
            action.execute(map);
        }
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