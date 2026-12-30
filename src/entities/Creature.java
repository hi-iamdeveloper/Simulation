package entities;

import map.Simulation;
import map.SimulationMap;
import path.BfsPathFinder;
import path.PathSearch;
import position.Position;

import java.util.*;

public abstract class Creature extends Entity {

    private final BfsPathFinder finder = new BfsPathFinder();

    public abstract void makeMove(SimulationMap map);

    protected void stepTowards(Position from, Position target, SimulationMap map) {
        PathSearch search = new PathSearch(from, target, map);
        List<Position> path = finder.findPath(search);
        if (path.isEmpty()) {
            return;
        }
        moveTo(path.getFirst(), map);
    }

    protected List<Position> findPositionsByType(SimulationMap map, Class<? extends Entity> targetType) {
        List<Position> result = new ArrayList<>();
        for (Entity entity : map.getAllEntities()) {
            if (targetType.isInstance(entity)) {
                map.getPosition(entity).ifPresent(result::add);
            }
        }
        return result;
    }

    protected Optional<Position> findNearestEntityPosition(Position from, SimulationMap map, Class<? extends Entity> targetType) {
        List<Position> positions = findPositionsByType(map, targetType);

        if (positions.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(findNearest(from, positions));
    }

    protected void moveTo(Position to, SimulationMap map) {
        Optional<Position> fromOpt = map.getPosition(this);

        if (fromOpt.isEmpty()) {
            return;
        }

        Position from = fromOpt.get();

        if (isMoveValid(from, to, map)) {
            map.removeEntity(from);
            map.placeEntity(this, to);
        }



    }

    private Position findNearest(Position from, List<Position> positions) {
        Position nearest = positions.getFirst();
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

    private boolean isMoveValid(Position from, Position to, SimulationMap map) {

        if (to == null) {
            return false;
        }

        return !from.equals(to) && map.isInBounds(to) && map.isCellEmpty(to);
    }
}