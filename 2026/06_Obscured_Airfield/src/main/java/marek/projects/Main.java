package marek.projects;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.function.UnaryOperator;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main {
    static void main() throws IOException {
        List<String> instructionManual = readInputFile("input");
        Map<Integer, Set<Integer>> connectionsMap = parseConnections(instructionManual);
        AirfieldLight[][] airfieldLightMap = createAirfieldLightMap(connectionsMap);
        System.out.println(airfieldLightMap[airfieldLightMap.length / 2][airfieldLightMap.length / 2]);

        List<Coordinates> actualCoordinates = List.of(
                findLightLocation(airfieldLightMap, 1),
                findLightLocation(airfieldLightMap, 2),
                findLightLocation(airfieldLightMap, 3)
        );
        List<Coordinates> expectedCoordinates = List.of(
                new Coordinates(47, 30),
                new Coordinates(29, 59),
                new Coordinates(56, 35)
        );
        List<UnaryOperator<Coordinates>> allPermutations = possibleCoordinatesPermutations(airfieldLightMap.length);
        UnaryOperator<Coordinates> neededPermutation = allPermutations.stream()
                .filter(transformation -> properTransformation(
                        transformation,
                        actualCoordinates,
                        expectedCoordinates
                ))
                .findFirst()
                .orElseThrow();
        Pair<Integer, Integer> neededDifferenceVector = differenceVector(
                neededPermutation.apply(actualCoordinates.get(0)),
                expectedCoordinates.get(0)
        );

        Coordinates finalCoordinates = findLightLocation(airfieldLightMap, 2026)
                .applyTransformation(neededPermutation)
                .shift(neededDifferenceVector);
        System.out.println(finalCoordinates);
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

    static AirfieldLight[][] createAirfieldLightMap(Map<Integer, Set<Integer>> connectionsMap) {
        Map.Entry<Integer, Set<Integer>> entry = connectionsMap.entrySet().stream()
                .filter(light -> light.getValue().size() == 2)
                .findFirst()
                .orElseThrow();
        int size = (int) Math.sqrt(connectionsMap.size());
        AirfieldLight[][] airfieldLightMap = new AirfieldLight[size][size];
        airfieldLightMap[0][0] = new AirfieldLight(entry.getKey());
        airfieldLightMap[0][1] = new AirfieldLight(entry.getValue().stream().findFirst().orElseThrow());
        airfieldLightMap[1][0] = new AirfieldLight(entry.getValue().stream()
                .filter(connection -> connection != airfieldLightMap[0][1].id())
                .findFirst()
                .orElseThrow()
        );
        airfieldLightMap[1][1] = new AirfieldLight(
                commonConnection(
                        connectionsMap,
                        airfieldLightMap[0][1].id(),
                        airfieldLightMap[1][0].id(),
                        airfieldLightMap[0][0].id()
                )
        );
        for (int i = 2; i < size; i++) {
            for (int j = 0; j <= i; j++) {
                if (j == 0) {
                    airfieldLightMap[i][j] = new AirfieldLight(notUsedConnectionY(connectionsMap, airfieldLightMap, i - 1, j));
                    airfieldLightMap[j][i] = new AirfieldLight(notUsedConnectionX(connectionsMap, airfieldLightMap, j, i - 1));
                } else {
                    airfieldLightMap[i][j] = new AirfieldLight(commonConnection(connectionsMap, airfieldLightMap[i][j - 1].id(), airfieldLightMap[i - 1][j].id(), airfieldLightMap[i - 1][j - 1].id()));
                    airfieldLightMap[j][i] = new AirfieldLight(commonConnection(connectionsMap, airfieldLightMap[j][i - 1].id(), airfieldLightMap[j - 1][i].id(), airfieldLightMap[j - 1][i - 1].id()));
                }
            }
        }
        return airfieldLightMap;
    }

    private static int commonConnection(Map<Integer, Set<Integer>> connectionsMap, int id1, int id2, int exclude) {
        Set<Integer> commonConnections = new HashSet<>(connectionsMap.get(id1));
        commonConnections.retainAll(connectionsMap.get(id2));
        commonConnections.remove(exclude);
        return commonConnections.iterator().next();
    }

    private static int notUsedConnectionX(Map<Integer, Set<Integer>> connectionsMap, AirfieldLight[][] airfieldLightMap, int elementX, int elementY) {
        int value = airfieldLightMap[elementX][elementY].id();
        return connectionsMap.get(value).stream()
                .filter(connection -> connection != airfieldLightMap[elementX + 1][elementY].id()
                        && connection != airfieldLightMap[elementX][elementY - 1].id())
                .findFirst()
                .orElseThrow();
    }

    private static int notUsedConnectionY(Map<Integer, Set<Integer>> connectionsMap, AirfieldLight[][] airfieldLightMap, int elementX, int elementY) {
        int value = airfieldLightMap[elementX][elementY].id();
        return connectionsMap.get(value).stream()
                .filter(connection -> connection != airfieldLightMap[elementX][elementY + 1].id()
                        && connection != airfieldLightMap[elementX - 1][elementY].id())
                .findFirst()
                .orElseThrow();
    }

    private static Coordinates findLightLocation(AirfieldLight[][] airfieldLightMap, int lightId) {
        for (int i = 0; i < airfieldLightMap.length; i++) {
            for (int j = 0; j < airfieldLightMap[i].length; j++) {
                if (airfieldLightMap[i][j].id() == lightId) {
                    return new Coordinates(i, j);
                }
            }
        }
        return null;
    }

    static List<UnaryOperator<Coordinates>> possibleCoordinatesPermutations(int size) {
        return IntStream.range(0, 4)
                .mapToObj(i -> List.of(
                        createPermutation(0, i, size),
                        createPermutation(1, i, size))
                )
                .flatMap(List::stream)
                .toList();
    }

    static UnaryOperator<Coordinates> createPermutation(int flip, int rotate, int size) {
        return c -> c.performTransformation(flip, rotate, size);
    }

    static boolean properTransformation(
            UnaryOperator<Coordinates> transformation,
            List<Coordinates> initial,
            List<Coordinates> target
    ) {
        return IntStream.range(0, initial.size())
                .mapToObj(i -> differenceVector(transformation.apply(initial.get(i)), target.get(i)))
                .distinct()
                .count() == 1;
    }

    static Pair<Integer, Integer> differenceVector(Coordinates firstLightCoordinates, Coordinates secondLightCoordinates) {
        return new Pair<>(secondLightCoordinates.x() - firstLightCoordinates.x(), secondLightCoordinates.y() - firstLightCoordinates.y());
    }
}
