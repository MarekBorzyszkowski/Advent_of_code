package marek.projects;

import java.io.*;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {
    static void main() throws IOException {
        String filename = "input";
        List<Integer> input = readInputFile(filename);
        List<Map.Entry<Integer, Integer>> frequencyMapSorted = getFrequencyMap(input);
        System.out.println("Top 3");
        System.out.println(
                frequencyMapSorted.get(0).getKey()
                * frequencyMapSorted.get(1).getKey()
                * frequencyMapSorted.get(2).getKey()
        );
        frequencyMapSorted.subList(0, 10).forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));

        List<Map.Entry<Integer, Integer>> lastThree = frequencyMapSorted.subList(frequencyMapSorted.size() - 3, frequencyMapSorted.size());
        System.out.println("Last 3");
        System.out.println(
                lastThree.get(0).getKey()
                * lastThree.get(1).getKey()
                * lastThree.get(2).getKey()
        );
        lastThree.forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));
    }

    static List<Integer> readInputFile(String filename) throws IOException {
        ClassLoader classLoader = Main.class.getClassLoader();
        URL resource = classLoader.getResource(filename);
        assert resource != null;
        Path path = Path.of(resource.getFile());
        return Files.readAllLines(path).stream()
                .map(Integer::parseInt)
                .toList();
    }

    static List<Map.Entry<Integer, Integer>> getFrequencyMap(List<Integer> input) {
        return input.stream()
                .collect(Collectors.toMap(
                        Function.identity(),
                        value -> 1,
                        Integer::sum
                ))
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .toList()
                .reversed();
    }
}
