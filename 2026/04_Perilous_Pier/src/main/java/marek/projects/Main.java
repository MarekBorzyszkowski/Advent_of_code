package marek.projects;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Main {

    public final static List<Character> characters = List.of('r', 'o', 'y', 'g', 'b', 'v');

    static void main() throws IOException {
        List<String> barcodes = readInputFile("input");
        barcodes.stream()
                .parallel()
                .map(Main::calculateNumberOfCharactersNeeded)
                .reduce(Integer::sum)
                .ifPresent(System.out::println);

        String concatenatedBarcodes = barcodes.stream().reduce("", (s1, s2) -> s1 + s2);
        System.out.println(concatenatedBarcodes);
        System.out.println(allBarcodesAtOnce(concatenatedBarcodes));
    }

    static ArrayList<String> readInputFile(String filename) throws IOException {
        ClassLoader classLoader = Main.class.getClassLoader();
        URL resource = classLoader.getResource(filename);
        assert resource != null;
        Path path = Path.of(resource.getFile());
        return new ArrayList<>(Files.readAllLines(path));
    }

    static Integer calculateNumberOfCharactersNeeded(String inputBarcode) {
        return IntStream.rangeClosed(1, inputBarcode.length()).filter(length ->
                        generateInstructions(length).stream()
                                .anyMatch(instruction -> instructionWorks(inputBarcode, instruction))
                ).boxed()
                .findFirst()
                .orElse(null);
    }

    static List<String> generateInstructions(int length) {
        return IntStream.range(0, Math.powExact(characters.size(), length))
                .mapToObj(i -> {
                    StringBuilder result = new StringBuilder();
                    while (i > 0) {
                        result.insert(0, characters.get(i % characters.size()));
                        i /= characters.size();
                    }
                    while (result.length() < length) {
                        result.insert(0, characters.getFirst());
                    }
                    return result.toString();
                })
                .toList();
    }

    static boolean instructionWorks(String inputBarcode, String instruction) {
        for (int i = 0; i < inputBarcode.length(); i++) {
            if (instruction.charAt(i % instruction.length()) != inputBarcode.charAt(i)
                    && inputBarcode.charAt(i) != '?') {
                return false;
            }
        }
        return true;
    }

    static Integer allBarcodesAtOnce(String barcode) {
        for (int i = 1; i <= barcode.length(); i++) {
            if (lengthApplicable(barcode, i)) {
                return i;
            }
        }
        return null;
    }

    static boolean lengthApplicable(String barcode, int length) {
        Map<Integer, Set<Character>> map = IntStream.range(0, length)
                .boxed()
                .collect(Collectors.toMap(i -> i, i -> new HashSet<>()));
        for (int i = length; i < barcode.length(); i += length) {
            for (int j = 0; j < length && i + j < barcode.length(); j++) {
                map.get(j).add(barcode.charAt(i + j));
            }
        }
        for (Set<Character> set : map.values()) {
            if (set.size() > 2 || (!set.contains('?') && set.size() == 2)) {
                return false;
            }
        }
        return true;
    }
}
