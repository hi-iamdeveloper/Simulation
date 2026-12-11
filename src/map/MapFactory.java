package map;

public class MapFactory {

    public SimulationMap create(int width, int height) {
        return new SimulationMap(width, height);
    }
}