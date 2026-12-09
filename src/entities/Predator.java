package entities;

import map.SimulationMap;
import position.BfsPathFinder;
import position.PathSearch;
import position.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Predator extends Creature {

    private final BfsPathFinder finder = new BfsPathFinder();

    public Predator() {
        super('W');
    }

    @Override
    public void makeMove(SimulationMap map) {
        Optional<Position> myPosOpt = map.getPosition(this);
        if (myPosOpt.isEmpty()) {
            return;
        }
        Position myPos = myPosOpt.get();

        Optional<Position> targetOpt = findNearestPrey(myPos, map);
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

    private Optional<Position> findNearestPrey(Position from, SimulationMap map) {
        List<Position> preyPositions = findPreyPositions(map);
        if (preyPositions.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(findNearest(from, preyPositions));
    }

    private List<Position> findPreyPositions(SimulationMap map) {
        List<Position> result = new ArrayList<>();
        for (Entity entity : map.getAllEntities()) {
            if (entity instanceof Herbivore) {
                map.getPosition(entity).ifPresent(result::add);
            }
        }
        return result;
    }

    private Position findNearest(Position from, List<Position> positions) {
        Position nearest = positions.get(0);
        int minDistance = from.distanceTo(nearest);

        for (Position pos : positions) {
            int distance = from.distanceTo(pos);
            if (distance < minDistance) {
                minDistance = distance;
                nearest = pos;
            }
        }
        return nearest;
    }

    private boolean isAdjacent(Position from, Position to) {
        int dx = Math.abs(from.x() - to.x());
        int dy = Math.abs(from.y() - to.y());
        return Math.max(dx, dy) == 1;
    }
    private void attack(Position preyPos, SimulationMap map) {
        map.removeEntity(preyPos);
    }

    private void stepTowards(Position from, Position target, SimulationMap map) {
        PathSearch search = new PathSearch(from, target, map);
        List<Position> path = finder.findPath(search);
        if (path.isEmpty()) {
            return;
        }
        map.moveEntity(this, path.get(0));
    }
}