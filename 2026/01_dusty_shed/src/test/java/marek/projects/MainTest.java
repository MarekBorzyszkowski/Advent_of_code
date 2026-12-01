package marek.projects;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void readInputFile_givenInputFileExists_shouldReadFile() throws IOException {
        String filename = "input";
        List<Integer> expected = List.of(123, 1, 456, 789, 1, 1);
        List<Integer> result = Main.readInputFile(filename);
        assertIterableEquals(expected, result);
    }

    @Test
    void getFrequencyMap_givenInput_shouldReturnFrequencyMap() {
        List<Integer> input = List.of(1, 2, 1, 3, 2, 1);
        List<Map.Entry<Integer, Integer>> expected = List.of(
                Map.entry(1, 3),
                Map.entry(2, 2),
                Map.entry(3, 1)
        );
        List<Map.Entry<Integer, Integer>> result = Main.getFrequencyMap(input);
        assertIterableEquals(expected, result);
    }
}