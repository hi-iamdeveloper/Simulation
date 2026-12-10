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
    Simulation simulation = new Simulation(20, 10);
    SimulationMap map = simulation.getMap();

    try {
        map.placeEntities();
    } catch (notInBoundException e) {
        return;
    }


    new InputListener(simulation).start();
    System.out.println("Симуляция начата, для выхода напишите \"q\"");
    simulation.start();
}
