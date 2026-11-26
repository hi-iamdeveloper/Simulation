public class MoveCreaturesAction {

    public void execute(SimulationMap map) {
        for (Creature creature : map.getAllCreatures()) {
            creature.makeMove(map);
        }
    }
}