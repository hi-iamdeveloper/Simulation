import actions.InitializeWorldAction;
import inputListener.InputListener;
import map.MapFactory;
import map.Simulation;
import map.SimulationMap;

void main() {
    SimulationMap map = new MapFactory().create(20, 10);
    Simulation simulation = new Simulation(map);

    simulation.addInitAction(new InitializeWorldAction());

    new InputListener(simulation).start();
    System.out.println("Симуляция начата, для выхода напишите \"q\"");
    simulation.start();
}