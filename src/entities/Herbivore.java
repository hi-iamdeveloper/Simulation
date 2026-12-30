package entities;

import map.SimulationMap;
import position.Position;

import java.util.List;
import java.util.Optional;

public class Herbivore extends Creature {

    private static final int FLEE_RADIUS = 3;

    @Override
    public void makeMove(SimulationMap map) {
        Optional<Position> myPosOpt = map.getPosition(this);
        if (myPosOpt.isEmpty()) {
            return;
        }
        Position myPos = myPosOpt.get();

        Optional<Position> predatorPosOpt = findNearestPredator(myPos, map);
        if (predatorPosOpt.isPresent()) {
            fleeFrom(myPos, predatorPosOpt.get(), map);
            return;
        }

        Optional<Position> targetOpt = findNearestEntityPosition(myPos, map, Grass.class);
        if (targetOpt.isEmpty()) {
            return;
        }
        Position target = targetOpt.get();

        if (isAdjacent(myPos, target)) {
            eatGrass(target, map);
            return;
        }

        stepTowards(myPos, target, map);
    }

    private Optional<Position> findNearestPredator(Position from, SimulationMap map) {
        Position nearest = null;
        int minDistance = Integer.MAX_VALUE;

        for (Entity entity : map.getAllEntities()) {
            if (entity instanceof Predator) {
                Optional<Position> posOpt = map.getPosition(entity);
                if (posOpt.isEmpty()) {
                    continue;
                }
                Position pos = posOpt.get();
                int distance = from.distanceTo(pos);
                if (distance <= FLEE_RADIUS && distance < minDistance) {
                    minDistance = distance;
                    nearest = pos;
                }
            }
        }
        return Optional.ofNullable(nearest);
    }

    private void fleeFrom(Position myPos, Position predatorPos, SimulationMap map) {
        int dx = myPos.x() - predatorPos.x();
        int dy = myPos.y() - predatorPos.y();

        int stepX = Integer.signum(dx);
        int stepY = Integer.signum(dy);

        Position fleeTarget = new Position(
                myPos.x() + stepX,
                myPos.y() + stepY
        );

        if (!map.isInBounds(fleeTarget) || !map.isCellEmpty(fleeTarget)) {
            fleeTarget = findAlternativeFleeTarget(myPos, predatorPos, map);
        }

        if (fleeTarget != null) {
            map.moveEntity(this, fleeTarget);
        }
    }

    private Position findAlternativeFleeTarget(Position myPos, Position predatorPos, SimulationMap map) {
        List<Position> candidates = List.of(
                new Position(myPos.x() + 1, myPos.y()),
                new Position(myPos.x() - 1, myPos.y()),
                new Position(myPos.x(), myPos.y() + 1),
                new Position(myPos.x(), myPos.y() - 1)
        );

        Position best = null;
        int bestDistance = -1;

        for (Position candidate : candidates) {
            if (!map.isInBounds(candidate) || !map.isCellEmpty(candidate)) {
                continue;
            }
            int distance = candidate.distanceTo(predatorPos);
            if (distance > bestDistance) {
                bestDistance = distance;
                best = candidate;
            }
        }
        return best;
    }

    private boolean isAdjacent(Position from, Position to) {
        return from.distanceTo(to) == 1;
    }

    private void eatGrass(Position grassPos, SimulationMap map) {
        map.removeEntity(grassPos);
    }

}