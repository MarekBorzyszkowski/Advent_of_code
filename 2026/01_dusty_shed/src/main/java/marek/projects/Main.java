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
        List<Map.Entry<Integer, Integer>> frequencyMap = getFrequencyMap(input);
        System.out.println(
                frequencyMap.get(0).getKey()
                * frequencyMap.get(1).getKey()
                * frequencyMap.get(2).getKey()
        );
        frequencyMap.subList(0, 10).forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));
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
