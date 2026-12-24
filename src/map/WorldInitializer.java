package map;

import entities.*;
import exceptions.NotInBoundException;
import position.Position;
import java.util.Random;

public class WorldInitializer {

    private static final int ROCK_COUNT = 3;
    private static final int HERBIVORE_COUNT = 4;
    private static final int PREDATOR_COUNT = 1;
    private static final int GRASS_COUNT = 3;

    private final Random random = new Random();

    public void init(SimulationMap map) {
        try {
            placeEntities(map);
        } catch (NotInBoundException e) {
            throw new RuntimeException("Не удалось разместить сущности", e);
        }
    }

    private void placeEntities(SimulationMap map) {

        if (countTotalEntities() > map.getWidth() * map.getHeight()) {
            throw new IllegalArgumentException("Too many entities to place (" + countTotalEntities() + ") for map capacity (" + map.getWidth() * map.getHeight() + ")");
        }

        for (int i = 0; i < ROCK_COUNT; i++) {
            map.placeEntity(new Rock(), getRandomEmptyPosition(map));
        }

        for (int i = 0; i < HERBIVORE_COUNT; i++) {
            map.placeEntity(new Herbivore(), getRandomEmptyPosition(map));
        }

        for (int i = 0; i < PREDATOR_COUNT; i++) {
            map.placeEntity(new Predator(), getRandomEmptyPosition(map));
        }

        for (int i = 0; i < GRASS_COUNT; i++) {
            map.placeEntity(new Grass(), getRandomEmptyPosition(map));
        }
    }

    private Position getRandomEmptyPosition(SimulationMap map) {

        Position position;

        do {

            position = new Position(random.nextInt(map.getWidth()), random.nextInt(map.getHeight()));

        } while (!map.isCellEmpty(position));

        return position;
    }

    private int countTotalEntities() {
        return ROCK_COUNT + HERBIVORE_COUNT + PREDATOR_COUNT + GRASS_COUNT;
    }

}