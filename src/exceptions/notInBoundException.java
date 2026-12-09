package exceptions;

import entities.Entity;
import position.Position;

import java.net.CookieHandler;

public class notInBoundException extends RuntimeException {

    private Entity entity;
    private Position position;

    public notInBoundException(Entity entity, Position position) {
        System.out.println("Entity " + entity + " couldn't be placed on position " + position + ", it's out of bounds!");
        this.entity = entity;
        this.position = position;
    }
}
