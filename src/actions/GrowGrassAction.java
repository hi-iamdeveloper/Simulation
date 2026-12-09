package actions;

import entities.Grass;
import map.SimulationMap;
import position.Position;

import java.util.Random;

public class GrowGrassAction implements Action {

    private static final double GROW_CHANCE = 0.0035;

    private final Random random = new Random();

    @Override
    public void execute(SimulationMap map) {
        for (int y = 0; y < map.getHeight(); y++) {
            for (int x = 0; x < map.getWidth(); x++) {
                Position pos = new Position(x, y);
                if (map.isCellEmpty(pos) && random.nextDouble() < GROW_CHANCE) {
                    map.placeEntity(new Grass(), pos);
                }
            }
        }
    }
}