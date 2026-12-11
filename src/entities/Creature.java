package entities;

import map.SimulationMap;

import java.util.*;

public abstract class Creature extends Entity {

    private final Random random = new Random();

    public abstract void makeMove(SimulationMap map);
}