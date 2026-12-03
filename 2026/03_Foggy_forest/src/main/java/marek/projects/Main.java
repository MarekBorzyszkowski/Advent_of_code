package marek.projects;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.stream.IntStream;

public class Main {
    static void main() throws IOException {
        List<String> forestMap = readInputFile("input");
        Long result = calculateSquaresInMap(forestMap, Main::calculateSquaresInMapForGivenLength);
        System.out.println(result);

        Long results2 = calculateSquaresInMap(forestMap, Main::calculateSquaresInMapForGivenLengthWithRotation);
        System.out.println(results2);
    }

    static ArrayList<String> readInputFile(String filename) throws IOException {
        ClassLoader classLoader = Main.class.getClassLoader();
        URL resource = classLoader.getResource(filename);
        assert resource != null;
        Path path = Path.of(resource.getFile());
        return new ArrayList<>(Files.readAllLines(path));
    }

    static Long calculateSquaresInMap(List<String> forestMap, BiFunction<List<String>, Integer, Long> countSquaresForLength) {
        return IntStream.range(
                        1,
                        Math.min(forestMap.size(), forestMap.getFirst().length())
                )
                .mapToLong(length -> countSquaresForLength.apply(forestMap, length))
                .sum();
    }

    static Long calculateSquaresInMapForGivenLength(List<String> forestMap, Integer length) {
        List<List<Integer>> allCombinations = getAllCombinations(forestMap, length);
        return allCombinations.stream()
                .filter(combination -> isSquare(combination, length, forestMap, 0))
                .count();
    }

    static Long calculateSquaresInMapForGivenLengthWithRotation(List<String> forestMap, Integer length) {
        List<List<Integer>> allCombinations = getAllCombinations(forestMap, length);
        return allCombinations.stream()
                .map(combination -> calculateSquaresWithRotation(combination, length, forestMap))
                .reduce(0L, Long::sum);
    }

    private static List<List<Integer>> getAllCombinations(List<String> forestMap, Integer length) {
        Integer shorterSide = Math.min(forestMap.size(), forestMap.getFirst().length());
        Integer longerSide = Math.max(forestMap.size(), forestMap.getFirst().length());
        boolean rowsLonger = forestMap.size() < forestMap.getFirst().length();
        return IntStream.range(0, shorterSide - length)
                .mapToObj(index ->
                        IntStream.range(0, longerSide - length)
                                .mapToObj(
                                        secondIndex ->
                                                rowsLonger
                                                        ? List.of(index, secondIndex)
                                                        : List.of(secondIndex, index)
                                ).toList()
                )
                .flatMap(List::stream)
                .toList();
    }

    private static Long calculateSquaresWithRotation(List<Integer> combination, Integer length, List<String> forestMap) {
        return IntStream.range(0, length)
                .mapToObj(rotation -> isSquare(combination, length, forestMap, rotation) ? 1L : 0L)
                .reduce(0L, Long::sum);
    }

    private static boolean isSquare(List<Integer> combination, Integer length, List<String> forestMap, Integer rotation) {
        return forestMap.get(combination.get(0)).charAt(combination.get(1) + rotation) == forestMap.get(combination.get(0) + length - rotation).charAt(combination.get(1))
                && forestMap.get(combination.get(0)).charAt(combination.get(1) + rotation) == forestMap.get(combination.get(0) + rotation).charAt(combination.get(1) + length)
                && forestMap.get(combination.get(0)).charAt(combination.get(1) + rotation) == forestMap.get(combination.get(0) + length).charAt(combination.get(1) + length - rotation)
                && forestMap.get(combination.get(0)).charAt(combination.get(1) + rotation) == '#';
    }
}
