package actions;

import entities.Creature;
import entities.Herbivore;
import entities.Predator;
import map.SimulationMap;

import java.util.List;

public class MoveCreaturesAction implements Action {

    @Override
    public void execute(SimulationMap map) {
        List<Creature> creatures = map.getAllCreatures();

        for (Creature creature : creatures) {
            if (creature instanceof Predator) {
                creature.makeMove(map);
            }
        }

        for (Creature creature : creatures) {
            if (creature instanceof Herbivore) {
                creature.makeMove(map);
            }
        }
    }
}