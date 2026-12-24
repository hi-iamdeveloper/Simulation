package exceptions;

import entities.Entity;
import position.Position;

public class CellOccupiedException extends RuntimeException {

    public CellOccupiedException(Position position) {
        super(position + " is occupied, entity couldn't be placed there!");
    }
}
