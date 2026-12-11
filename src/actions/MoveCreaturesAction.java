package actions;

import entities.Creature;
import entities.Herbivore;
import entities.Predator;
import map.SimulationMap;
import entities.Entity;

import java.util.ArrayList;
import java.util.List;

public class MoveCreaturesAction implements Action {

    @Override
    public void execute(SimulationMap map) {
        List<Creature> creatures = collectCreatures(map);

        moveAll(creatures, Predator.class, map);
        moveAll(creatures, Herbivore.class, map);
    }

    private List<Creature> collectCreatures(SimulationMap map) {
        List<Creature> creatures = new ArrayList<>();
        for (Entity entity : map.getAllEntities()) {
            if (entity instanceof Creature c) {
                creatures.add(c);
            }
        }
        return creatures;
    }

    private void moveAll(List<Creature> creatures, Class<? extends Creature> type, SimulationMap map) {
        for (Creature creature : creatures) {
            if (type.isInstance(creature)) {
                creature.makeMove(map);
            }
        }
    }
}

