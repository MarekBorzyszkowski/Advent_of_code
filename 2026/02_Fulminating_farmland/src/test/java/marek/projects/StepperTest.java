package marek.projects;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StepperTest {

    private Stepper stepper = new Stepper("ABCDEFG");

    @Test
    void countSteps_nextStepNotRepeatingPatter_expectedValue() {
        char start = 'A';
        char end = 'B';
        int expectedValue = 1;
        int actualValue = stepper.countSteps(start, end);
        assertEquals(expectedValue, actualValue);
    }
}