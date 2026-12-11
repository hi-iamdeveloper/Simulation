package entities;

public abstract class Entity {

    @Override
    public String toString() {
        return getClass().getSimpleName();
    }

}