import entities.Grass;
import entities.Herbivore;
import entities.Predator;
import entities.Rock;
import inputListener.InputListener;
import map.Simulation;
import map.SimulationMap;
import position.Position;

void main() {
    Simulation simulation = new Simulation(20, 10);
    SimulationMap map = simulation.getMap();

    map.placeEntity(new Rock(), new Position(3, 3));
    map.placeEntity(new Rock(), new Position(12, 2));
    map.placeEntity(new Rock(), new Position(7, 7));

    map.placeEntity(new Herbivore(), new Position(10, 5));
    map.placeEntity(new Herbivore(), new Position(2, 8));
    map.placeEntity(new Herbivore(), new Position(17, 4));
    map.placeEntity(new Herbivore(), new Position(5, 1));

    map.placeEntity(new Predator(), new Position(4, 2));

    map.placeEntity(new Grass(), new Position(7, 2));
    map.placeEntity(new Grass(), new Position(14, 4));
    map.placeEntity(new Grass(), new Position(5, 8));

    new InputListener(simulation).start();
    simulation.start();
}
