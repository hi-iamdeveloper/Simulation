package actions;

import map.SimulationMap;
import map.WorldInitializer;

public class InitializeWorldAction implements Action {
    private final WorldInitializer initializer = new WorldInitializer();

    @Override
    public void execute(SimulationMap map) {
        initializer.init(map);
    }
}