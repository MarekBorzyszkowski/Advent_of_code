package marek.projects;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CoordinatesTest {

    @Test
    void flipX() {
        Coordinates initial = new Coordinates(2, 3);
        int size = 11;
        Coordinates expected = new Coordinates(2, 8);
        Coordinates result = initial.flipX(size);
        assertEquals(expected, result);
    }

    @Test
    void flipY() {
        Coordinates initial = new Coordinates(2, 3);
        int size = 11;
        Coordinates expected = new Coordinates(9, 3);
        Coordinates result = initial.flipY(size);
        assertEquals(expected, result);
    }

    @Test
    void rotateClockwise() {
        Coordinates initial = new Coordinates(2, 3);
        int size = 11;
        Coordinates expected = new Coordinates(3, 8);
        Coordinates result = initial.rotateClockwise(size);
        assertEquals(expected, result);
    }

    @Test
    void rotateCounterClockwise() {
        Coordinates initial = new Coordinates(2, 3);
        int size = 11;
        Coordinates expected = new Coordinates(7, 2);
        Coordinates result = initial.rotateCounterClockwise(size);
        assertEquals(expected, result);
    }
}