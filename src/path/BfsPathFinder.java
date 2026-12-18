package path;

import position.Position;

import java.util.*;

public class BfsPathFinder {

    public List<Position> findPath(PathSearch search) {
        Optional<Map<Position, Position>> cameFrom = findPathMap(search);
        if (cameFrom.isEmpty()) {
            return List.of();
        }
        return reconstructPath(cameFrom.get(), search);
    }

    private Optional<Map<Position, Position>> findPathMap(PathSearch search) {
        Queue<Position> queue = new LinkedList<>();
        Set<Position> visited = new HashSet<>();
        Map<Position, Position> cameFrom = new HashMap<>();

        Position start = search.start();
        Position target = search.target();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            Position current = queue.poll();

            if (current.equals(target)) {
                return Optional.of(cameFrom);
            }

            for (Position neighbor : getNeighbors(current)) {
                if (!canEnter(neighbor, search, visited)) {
                    continue;
                }
                visited.add(neighbor);
                cameFrom.put(neighbor, current);
                queue.add(neighbor);
            }
        }

        return Optional.empty();
    }

    private boolean canEnter(Position neighbor, PathSearch search, Set<Position> visited) {
        if (visited.contains(neighbor)) {
            return false;
        }
        if (!search.map().isInBounds(neighbor)) {
            return false;
        }

        return search.map().getEntity(neighbor).isEmpty() || neighbor.equals(search.target());
    }

    private List<Position> getNeighbors(Position pos) {
        return List.of(
                new Position(pos.x(), pos.y() - 1),
                new Position(pos.x(), pos.y() + 1),
                new Position(pos.x() - 1, pos.y()),
                new Position(pos.x() + 1, pos.y())
        );
    }

    private List<Position> reconstructPath(Map<Position, Position> cameFrom, PathSearch search) {
        List<Position> path = new ArrayList<>();
        Position current = search.target();

        while (!current.equals(search.start())) {
            path.add(current);
            current = cameFrom.get(current);
        }

        Collections.reverse(path);
        return path;
    }
}