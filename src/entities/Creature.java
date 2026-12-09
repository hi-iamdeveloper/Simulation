package entities;

import map.SimulationMap;

import java.util.*;

public abstract class Creature extends Entity {

    private final Random random = new Random();

    protected Creature(char symbol) {
        super(symbol);
    }

    public abstract void makeMove(SimulationMap map);
}