package entities;

import map.SimulationMap;
import position.Position;

import java.util.Optional;

public class Predator extends Creature {

    @Override
    public void makeMove(SimulationMap map) {
        Optional<Position> myPosOpt = map.getPosition(this);
        if (myPosOpt.isEmpty()) {
            return;
        }
        Position myPos = myPosOpt.get();

        Optional<Position> targetOpt = findNearestEntityPosition(myPos, map, Herbivore.class);
        if (targetOpt.isEmpty()) {
            return;
        }
        Position target = targetOpt.get();

        if (isAdjacent(myPos, target)) {
            attack(target, map);
            return;
        }

        stepTowards(myPos, target, map);
    }

    private boolean isAdjacent(Position from, Position to) {
        int dx = Math.abs(from.x() - to.x());
        int dy = Math.abs(from.y() - to.y());
        return Math.max(dx, dy) == 1;
    }
    private void attack(Position preyPos, SimulationMap map) {
        map.removeEntity(preyPos);
    }

}