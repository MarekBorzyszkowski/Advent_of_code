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
        Map<Integer, Set<Integer>> connectionsMap = parseConnections(instructionManual);
        AirfieldLight[][] airfieldLightMap = createAirfieldLightMap(connectionsMap);
        System.out.println(airfieldLightMap[airfieldLightMap.length/2][airfieldLightMap.length/2]);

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
                    airfieldLightMap[i][j] = new AirfieldLight(notUsedConnectionY(connectionsMap, airfieldLightMap, i-1, j));
                    airfieldLightMap[j][i] = new AirfieldLight(notUsedConnectionX(connectionsMap, airfieldLightMap, j, i-1));
                } else {
                    airfieldLightMap[i][j] = new AirfieldLight(commonConnection(connectionsMap, airfieldLightMap[i][j-1].id(), airfieldLightMap[i-1][j].id(), airfieldLightMap[i-1][j-1].id()));
                    airfieldLightMap[j][i] = new AirfieldLight(commonConnection(connectionsMap, airfieldLightMap[j][i-1].id(), airfieldLightMap[j-1][i].id(), airfieldLightMap[j-1][i-1].id()));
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
                .filter(connection -> connection != airfieldLightMap[elementX+1][elementY].id()
                        && connection != airfieldLightMap[elementX][elementY-1].id())
                .findFirst()
                .orElseThrow();
    }

    private static int notUsedConnectionY(Map<Integer, Set<Integer>> connectionsMap, AirfieldLight[][] airfieldLightMap, int elementX, int elementY) {
        int value = airfieldLightMap[elementX][elementY].id();
        return connectionsMap.get(value).stream()
                .filter(connection -> connection != airfieldLightMap[elementX][elementY+1].id()
                        && connection != airfieldLightMap[elementX-1][elementY].id())
                .findFirst()
                .orElseThrow();
    }
}
