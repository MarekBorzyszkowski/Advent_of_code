package marek.projects;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.FieldSource;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.params.provider.Arguments.arguments;

class MainTest {

    @Test
    void readInputFile_properFile_linesRead() throws IOException {
        List<String> expected = List.of(
                ".....",
                "#####",
                ".#.#.",
                "#.#.#",
                "..#.."
        );
        List<String> actual = Main.readInputFile("input_for_loading_test");
        assertIterableEquals(expected, actual);
    }

    @ParameterizedTest
    @FieldSource("mapWithNumberOfSquares")
    void calculateSquaresInMap_givenMap_calculatesCorrectAmount(List<String> map, Long numberOfSquares) {
        assertEquals(numberOfSquares, Main.calculateSquaresInMap(map, Main::calculateSquaresInMapForGivenLength));
    }

    private static final List<Arguments> mapWithNumberOfSquares = List.of(
            arguments(
                    List.of(
                            ".....",
                            "#####",
                            ".#.#.",
                            "#.#.#",
                            "..#.."
                    ),
                    2L
            ),
            arguments(
                    List.of(
                            ".....",
                            "#####",
                            ".###.",
                            "#.#.#",
                            "..#.."
                    ),
                    4L
            ),
            arguments(
                    List.of(
                            ".###.",
                            "#####",
                            ".###.",
                            "#.#.#",
                            "..#.."
                    ),
                    7L
            )
    );

    @ParameterizedTest
    @FieldSource("mapWithNumberOfSquaresWithRotation")
    void calculateSquaresInMap_givenMap_calculatesCorrectAmountWithRotations(List<String> map, Long numberOfSquares) {
        assertEquals(numberOfSquares, Main.calculateSquaresInMap(map, Main::calculateSquaresInMapForGivenLengthWithRotation));
    }

    private static final List<Arguments> mapWithNumberOfSquaresWithRotation = List.of(
            arguments(
                    List.of(
                            ".....",
                            "#####",
                            ".#.#.",
                            "#.#.#",
                            "..#.."
                    ),
                    5L
            ),
            arguments(
                    List.of(
                            ".....",
                            "#####",
                            ".###.",
                            "#.#.#",
                            "..#.."
                    ),
                    7L
            ),
            arguments(
                    List.of(
                            ".###.",
                            "#####",
                            ".###.",
                            "#.#.#",
                            "..#.."
                    ),
                    13L
            )
    );
}