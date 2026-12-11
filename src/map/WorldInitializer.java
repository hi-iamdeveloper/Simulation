package map;

import exceptions.notInBoundException;

public class WorldInitializer {

    public void init(SimulationMap map) {
        try {
            map.placeEntities();
        } catch (notInBoundException e) {
            throw new RuntimeException("Не удалось разместить сущности", e);
        }
    }
}