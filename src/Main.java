import actions.InitializeWorldAction;
import inputListener.SimulationController;
import map.MapFactory;
import map.Renderer;
import map.Simulation;
import map.SimulationMap;

Renderer renderer = Renderer.getInstance();

void main() {
    SimulationMap map = new MapFactory().create(20, 10);
    Simulation simulation = new Simulation(map);

    simulation.addInitAction(new InitializeWorldAction());

    new SimulationController(simulation).start();
    printStartMessage();
    simulation.start();
}

public void printStartMessage() {
    System.out.println("Симуляция начата!");
    renderer.printMenu();
}