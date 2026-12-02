package marek.projects;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;
import java.util.Map;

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

    @Test
    void getOccurrenceMap_givenText_returnsOccurrenceMap() {
        String program = "roygbvrrgg";
        Map<Character, Integer> expectedOccurrenceMap = Map.of('r', 3, 'o', 1, 'y', 1, 'g', 3, 'b', 1, 'v', 1);
        Map<Character, Integer> actualOccurrenceMap = Main.getOccurranceMap(program);
        assertEquals(expectedOccurrenceMap, actualOccurrenceMap);
    }

    @ParameterizedTest()
    @CsvSource({
            "rybryb,32",
            "vrvbvg,33",
            "groovyyoyo,55",
            "roygbvroygbvroygbv,103"
    })
    void longestPathLength_havingOccurrences_returnLongestPath(String program, Integer expectedLongestPathLength) {
        String pattern = "roygbv";
        Map<Character, Integer> occurrenceMap = Main.getOccurranceMap(program);
        int actualLongestPathLength = Main.longestPathLength(pattern, occurrenceMap);
        assertEquals(expectedLongestPathLength, actualLongestPathLength);
    }
}