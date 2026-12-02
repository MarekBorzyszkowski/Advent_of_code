package marek.projects;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StepperTest {

    private final String pattern = "ABCDEFG";
    private final Stepper stepper = new Stepper(pattern);

    @Test
    void countSteps_nextStepNotRepeatingPatter_expectedValue() {
        char start = 'A';
        char end = 'B';
        int expectedValue = 1;
        int actualValue = stepper.countSteps(start, end);
        assertEquals(expectedValue, actualValue);
    }

    @Test
    void countSteps_nextStepRepeatingPatter_expectedValue() {
        char start = 'C';
        char end = 'A';
        int expectedValue = 5;
        int actualValue = stepper.countSteps(start, end);
        assertEquals(expectedValue, actualValue);
    }

    @Test
    void countSteps_nextStepRepeatingPatter_expectedValue2() {
        char start = 'A';
        char end = 'A';
        int expectedValue = pattern.length();
        int actualValue = stepper.countSteps(start, end);
        assertEquals(expectedValue, actualValue);
    }
}