package marek.projects;

import java.util.function.UnaryOperator;

public record Coordinates(int x, int y) {
    public Coordinates flipX(int size) {
        return new Coordinates(x, size - y);
    }

    public Coordinates flipY(int size) {
        return new Coordinates(size - x, y);
    }

    public Coordinates rotateClockwise(int size) {
        int dx = x - size / 2, dy = y - size / 2;
        int resultX = size / 2 + dy;
        int resultY = size / 2 - dx;
        return new Coordinates(resultX, resultY);
    }

    public Coordinates rotateCounterClockwise(int size) {
        int dx = x - size / 2, dy = y - size / 2;
        int resultX = size / 2 - dy;
        int resultY = size / 2 + dx;
        return new Coordinates(resultX, resultY);
    }

    public Coordinates performTransformation(int flipXTimes, int rotateClockwiseTimes, int size) {
        Coordinates result = this;
        for (int i = 0; i < flipXTimes; i++) {
            result = result.flipX(size);
        }
        for (int i = 0; i < rotateClockwiseTimes; i++) {
            result = result.rotateClockwise(size);
        }
        return result;
    }

    public Coordinates shift(Pair<Integer, Integer> differenceVector) {
        return new Coordinates(x + differenceVector.left(), y + differenceVector.right());
    }

    public Coordinates applyTransformation(UnaryOperator<Coordinates> transformation) {
        return transformation.apply(this);
    }
}
