package marek.projects;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static marek.projects.Main.readInputFile;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void getNumberOfSteps_givenProgram_properNumberOfSteps() throws IOException {
        String filename = "input";
        String program = readInputFile(filename);
        String pattern = "roygbv";
        int expectedNumberOfSteps = 3665;
        int actualNumberOfSteps = Main.getNumberOfSteps(pattern, program);
        assertEquals(expectedNumberOfSteps, actualNumberOfSteps);
    }
}