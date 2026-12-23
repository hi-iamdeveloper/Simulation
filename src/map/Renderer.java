package map;

import entities.*;
import position.Position;

import java.util.Map;
import java.util.Optional;

public class Renderer {

    private static final Renderer INSTANCE = new Renderer();

    private Renderer() {
    }

    public static Renderer getInstance() {
        return INSTANCE;
    }

    public void render(SimulationMap map) {
        for (int y = 0; y < map.getHeight(); y++) {
            for (int x = 0; x < map.getWidth(); x++) {
                String cellSymbol = getCellSymbol(map, new Position(x, y));
                printSymbol(cellSymbol);
            }
            System.out.println();
        }
    }

    private String getCellSymbol(SimulationMap map, Position position) {
        Optional<Entity> entityOptional = map.getEntity(position);
        if (entityOptional.isPresent()) {
            Entity entity = entityOptional.get();
            return SPRITES.get(entity.getClass());
        }
        return "▢";
    }

    private void printSymbol(String symbol) {
        System.out.print(symbol);
    }

    private static final Map<Class<? extends Entity>, String> SPRITES = Map.of(
            Predator.class,  "\u001B[31mP\u001B[0m",  // красный P
            Herbivore.class, "\u001B[37mH\u001B[0m",  // белый H
            Grass.class,     "\u001B[32mg\u001B[0m",  // зелёный g
            Rock.class,      "\u001B[90m#\u001B[0m"   // серый #
    ); // к сожалению сколько бы я не пытался, но идеешка упорно отказывалась нормально показывать эмодзи
    // поэтому я решил остановиться на разукрашенных буквах

    public void printMenu() {
        System.out.println("Для паузы симуляции - \"p\"");
        System.out.println("Для остановки симуляции - \"q\"");
        System.out.println("Для возобновления симуляции после паузын - \"r\"");
        System.out.println("Чтобы сделать только 1 ход - \"t\"");
    }

}
