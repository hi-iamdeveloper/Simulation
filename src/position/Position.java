package position;

public record Position(int x, int y) {

    public int distanceTo(Position other) {
        return Math.abs(x - other.x()) + Math.abs(y - other.y());
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

}