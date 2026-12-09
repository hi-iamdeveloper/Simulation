package map;

import entities.Creature;
import entities.Entity;
import position.Position;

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

        if (!isCellEmpty(to)) {
            return;
        }

        entities.remove(from);
        entities.put(to, entity);
    }

    public void placeEntity(Entity entity, Position position) {

        if (isInBounds(position)) {
            entities.put(position, entity);
        } else {
            throw new
        }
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

    public List<Creature> getAllCreatures() {
        List<Creature> result = new ArrayList<>();
        for (Entity entity : getAllEntities()) {
            if (entity instanceof Creature) {
                result.add((Creature) entity);
            }
        }
        return result;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}