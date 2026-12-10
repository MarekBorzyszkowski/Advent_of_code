package marek.projects;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void appendA() {
        assertEquals(1, Main.appendA(0, 1));
        assertEquals(12, Main.appendA(1, 2));
        assertEquals(123, Main.appendA(12, 3));
    }

    @Test
    void multiplyA() {
        assertEquals(0, Main.multiplyA(0, 5));
        assertEquals(6, Main.multiplyA(2, 3));
        assertEquals(35, Main.multiplyA(5, 7));
    }

    @Test
    void divideA() {
        assertEquals(0, Main.divideA(0, 5));
        assertEquals(0, Main.divideA(4, 5));
        assertEquals(1, Main.divideA(5, 5));
        assertEquals(1, Main.divideA(6, 5));
        assertEquals(6, Main.divideA(33, 5));
    }

    @Test
    void switchAToB() {
        assertEquals(0, Main.switchAToB(0, 1, 2));
        assertEquals(2, Main.switchAToB(1, 1, 2));
        assertEquals(111, Main.switchAToB(121, 2, 1));
        assertEquals(113, Main.switchAToB(123, 2, 1));
        assertEquals(222, Main.switchAToB(333, 3, 2));
    }

    @Test
    void octal() {
        assertEquals(0, Main.octal(0));
        assertEquals(7, Main.octal(7));
        assertEquals(10, Main.octal(8));
        assertEquals(255, Main.octal(173));
    }

    @Test
    void backspace() {
        assertEquals(0, Main.backspace(0));
        assertEquals(0, Main.backspace(1));
        assertEquals(1, Main.backspace(10));
        assertEquals(12, Main.backspace(121));
        assertEquals(123, Main.backspace(1232));
    }

    @Test
    void createPossibleResultsTask2() {
        assertEquals(35332647, Main.createPossibleResultsTask2(buttons).stream().reduce(0, Integer::sum));
    }

    private final List<Function<Integer, Integer>> buttons = List.of(
            x -> Main.appendA(x, 9),
            x -> Main.multiplyA(x, 9),
            x -> Main.divideA(x, 2),
            x -> Main.switchAToB(x, 1, 9),
            x -> Main.octal(x),
            x -> Main.backspace(x)
    );
}