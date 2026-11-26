public class Main {
    public static void main(String[] args) {
        SimulationMap map = new SimulationMap(10, 5);

        Herbivore rabbit = new Herbivore();
        Grass grass = new Grass();

        map.placeEntity(rabbit, new Position(1, 2));
        map.placeEntity(grass, new Position(7, 2));

        Renderer renderer = new Renderer();

        for (int turn = 0; turn < 10; turn++) {
            System.out.println("=== Ход " + turn + " ===");
            renderer.render(map);
            System.out.println();

            rabbit.makeMove(map);
        }
    }
}