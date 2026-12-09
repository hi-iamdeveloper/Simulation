package actions;

import entities.Creature;
import entities.Herbivore;
import entities.Predator;
import map.SimulationMap;

import java.util.List;

public class MoveCreaturesAction implements Action {

    @Override
    public void execute(SimulationMap map) {
        List<Creature> creatures = map.getEntities(Creature.class);

        for (Creature creature : creatures) {
            creature.makeMove(map);
        }
    }
}