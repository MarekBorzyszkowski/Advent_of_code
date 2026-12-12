package marek.projects;

public record Coordinates(int x, int y) {
    public Coordinates flipX(int size) {
        return new Coordinates(x, size - y);
    }

    public Coordinates flipY(int size) {
        return new Coordinates(size - x, y);
    }

    public Coordinates rotateClockwise(int size) {
        int dx = x - size/2, dy = y - size/2;
        int resultX = size/2 + dy;
        int resultY = size/2 - dx;
        return new Coordinates(resultX, resultY);
    }

    public Coordinates rotateCounterClockwise(int size) {
        int dx = x - size/2, dy = y - size/2;
        int resultX = size/2 - dy;
        int resultY = size/2 + dx;
        return new Coordinates(resultX, resultY);
    }
}
