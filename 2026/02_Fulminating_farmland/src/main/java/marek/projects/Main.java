package marek.projects;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Gatherers;

public class Main {
    static void main() throws IOException {
        String filename = "input";
        String program = readInputFile(filename);
        String pattern = "roygbv";

        int numberOfSteps = getNumberOfSteps(pattern, program);
        System.out.println("Result of given program = " + numberOfSteps);

        Map<Character, Integer> occurrenceMap = getOccurranceMap(program);
        Integer longestPath = longestPathLength(pattern, occurrenceMap);
        System.out.println("Longest path length = " + longestPath);
    }

    static String readInputFile(String filename) throws IOException {
        ClassLoader classLoader = Main.class.getClassLoader();
        URL resource = classLoader.getResource(filename);
        assert resource != null;
        Path path = Path.of(resource.getFile());
        return Files.readString(path).trim();
    }

    static int getNumberOfSteps(String pattern, String program) {
        Stepper stepper = new Stepper(pattern);
        String programWithInitialElement = pattern.charAt(0) + program;
        //noinspection SequencedCollectionMethodCanBeUsed
        return programWithInitialElement.chars()
                .mapToObj(c -> (char) c)
                .gather(Gatherers.windowSliding(2))
                .reduce(
                        0,
                        (a, b) -> a + stepper.countSteps(b.get(0), b.get(1)),
                        Integer::sum
                );
    }

    static Map<Character, Integer> getOccurranceMap(String program) {
        return program.chars()
                .mapToObj(c -> (char) c)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                Collectors.summingInt(_ -> 1)
                        )
                );
    }

    static Integer longestPathLength(String pattern, Map<Character, Integer> occurrenceMap) {
        //noinspection WrapperTypeMayBePrimitive
        Character currentElement = pattern.charAt(0);
        Stepper stepper = new Stepper(pattern);
        //noinspection WrapperTypeMayBePrimitive
        Integer sum = 0;
        while (!occurrenceMap.isEmpty()) {
            //noinspection WrapperTypeMayBePrimitive
            Character maxElement = occurrenceMap.keySet().stream()
                    .findAny()
                    .orElseThrow();
            for (Character nextElement : occurrenceMap.keySet()) {
                if (stepper.countSteps(currentElement, nextElement) > stepper.countSteps(currentElement, maxElement)) {
                    maxElement = nextElement;
                }
            }
            sum += stepper.countSteps(currentElement, maxElement);
            occurrenceMap.put(maxElement, occurrenceMap.get(maxElement) - 1);
            currentElement = maxElement;
            sum += occurrenceMap.get(currentElement) * pattern.length();
            occurrenceMap.remove(currentElement);
        }
        return sum;
    }
}
