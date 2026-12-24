package map;

import entities.*;
import position.Position;
import exceptions.*;

import java.util.*;

public class SimulationMap {

    private final int width;
    private final int height;
    private final Map<Position, Entity> entities;

    public SimulationMap(int width, int height) {
        this.width = width;
        this.height = height;
        this.entities = new HashMap<>();
    }

    public void moveEntity(Entity entity, Position to) {
        Optional<Position> fromOpt = getPosition(entity);
        if (fromOpt.isEmpty()) {
            return;
        }

        Position from = fromOpt.get();

        if (from.equals(to)) {
            return;
        }

        if (!isInBounds(to)) {
            return;
        }

        if (!isCellEmpty(to)) {
            return;
        }

        entities.remove(from);
        entities.put(to, entity);
    }

    public void removeEntity(Position position) {
        entities.remove(position);
    }

    public Optional<Entity> getEntity(Position position) {
        return Optional.ofNullable(entities.get(position));
    }

    public Optional<Position> getPosition(Entity entity) {
        for (Map.Entry<Position, Entity> entry : entities.entrySet()) {
            if (entry.getValue() == entity) {
                return Optional.of(entry.getKey());
            }
        }
        return Optional.empty();
    }

    public boolean isCellEmpty(Position position) {
        return !entities.containsKey(position);
    }

    public boolean isInBounds(Position position) {
        return position.x() >= 0 && position.x() < width
                && position.y() >= 0 && position.y() < height;
    }

    public Collection<Entity> getAllEntities() {
        return Collections.unmodifiableCollection(entities.values());
    }

    public <T extends Entity> List<T> getEntities(Class<T> type) {
        List<T> result = new ArrayList<>();
        for (Entity e : entities.values()) {
            if (type.isInstance(e)) {
                result.add(type.cast(e));
            }
        }
        return result;
    }

    public void placeEntity(Entity entity, Position position) throws NotInBoundException {

        if (!isInBounds(position)) {
            throw new NotInBoundException(entity, position);
        } else if (!isCellEmpty(position)) {
            throw new CellOccupiedException(position);
        }

        entities.put(position, entity);

    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getSize() {
        return getWidth() * getHeight();
    }
}