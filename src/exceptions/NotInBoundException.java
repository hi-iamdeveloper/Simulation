package exceptions;

import entities.Entity;
import position.Position;

public class NotInBoundException extends RuntimeException {

    public NotInBoundException(Entity entity, Position position) {
        super("Entity " + entity + " couldn't be placed on position " + position + ", it's out of bounds!");
    }
}
