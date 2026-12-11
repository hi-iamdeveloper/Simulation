import entities.Grass;
import entities.Herbivore;
import entities.Predator;
import entities.Rock;
import inputListener.InputListener;
import map.Simulation;
import map.SimulationMap;
import position.Position;
import exceptions.*;

void main() {
    SimulationMap map = new SimulationMap(20, 10);

    try {
        map.placeEntities();
    } catch (notInBoundException e) {
        return;
    }

    Simulation simulation = new Simulation(map);

    new InputListener(simulation).start();
    System.out.println("Симуляция начата, для выхода напишите \"q\"");
    simulation.start();
}
