import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Herbivore extends Creature {

    private final BfsPathFinder finder = new BfsPathFinder();

    public Herbivore() {
        super('R');
    }

    @Override
    public void makeMove(SimulationMap map) {
        Optional<Position> myPosOpt = map.getPosition(this);
        if (myPosOpt.isEmpty()) {
            return;
        }
        Position myPos = myPosOpt.get();

        Optional<Position> targetOpt = findNearestGrass(myPos, map);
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

    private Optional<Position> findNearestGrass(Position from, SimulationMap map) {
        List<Position> grassPositions = findGrassPositions(map);
        if (grassPositions.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(findNearest(from, grassPositions));
    }

    private List<Position> findGrassPositions(SimulationMap map) {
        List<Position> result = new ArrayList<>();
        for (Entity entity : map.getAllEntities()) {
            if (entity instanceof Grass) {
                map.getPosition(entity).ifPresent(result::add);
            }
        }
        return result;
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

    private boolean isAdjacent(Position from, Position to) {
        return from.distanceTo(to) == 1;
    }

    private void eatGrass(Position grassPos, SimulationMap map) {
        map.removeEntity(grassPos);
    }

    private void stepTowards(Position from, Position target, SimulationMap map) {
        PathSearch search = new PathSearch(from, target, map);
        List<Position> path = finder.findPath(search);
        if (path.isEmpty()) {
            return;
        }
        map.moveEntity(this, path.getFirst());
    }
}