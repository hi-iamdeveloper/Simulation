package path;

import map.SimulationMap;
import position.Position;

public record PathSearch(Position start, Position target, SimulationMap map) {

}