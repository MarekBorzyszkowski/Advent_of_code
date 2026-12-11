package marek.projects;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Stream;

public class Main {
    static void main() throws IOException {
        List<String> instructionManual = readInputFile("input");
        Map<Integer, Set<Integer>> connectionsMap = new HashMap<>();
    }

    static ArrayList<String> readInputFile(String filename) throws IOException {
        ClassLoader classLoader = Main.class.getClassLoader();
        URL resource = classLoader.getResource(filename);
        assert resource != null;
        Path path = Path.of(resource.getFile());
        return new ArrayList<>(Files.readAllLines(path));
    }

    static Map<Integer, Set<Integer>> parseConnections(List<String> instructionManual) {
        Map<Integer, Set<Integer>> connectionsMap = new HashMap<>();
        instructionManual.forEach(line -> {
            String[] connections = line.split("-");
            Integer from = Integer.parseInt(connections[0]);
            List<Integer> to = Stream.of(connections[1].split(","))
                    .map(Integer::parseInt)
                    .toList();

            to.forEach(t -> {
                connectionsMap.computeIfAbsent(from, _ -> new HashSet<>()).add(t);
                connectionsMap.computeIfAbsent(t, _ -> new HashSet<>()).add(from);
            });
        });
        return connectionsMap;
    }
}
