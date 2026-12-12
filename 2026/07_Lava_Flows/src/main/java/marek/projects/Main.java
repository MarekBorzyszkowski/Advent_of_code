package marek.projects;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() throws IOException {
        List<String> lines = readInputFile("input");

    }

    static ArrayList<String> readInputFile(String filename) throws IOException {
        ClassLoader classLoader = Main.class.getClassLoader();
        URL resource = classLoader.getResource(filename);
        assert resource != null;
        Path path = Path.of(resource.getFile());
        return new ArrayList<>(Files.readAllLines(path));
    }

    static Location parseInputLine(String line) {
        String[] parts = line.split(" ");
        String name = parts[0];
        LocationDescription locationDescription = parseLocationDescription(parts);
        Pair extractedPair = parsePair(parts, locationDescription);
        return switch (locationDescription) {
            case AT -> new Location(name, locationDescription, extractedPair, null);
            case FROM -> new Location(name, locationDescription, extractedPair, parts[4]);
            case BETWEEN -> new Location(name, locationDescription, extractedPair, null);
        };
    }

    private static LocationDescription parseLocationDescription(String[] parts) {
        if ("at".equals(parts[2])) {
            return LocationDescription.AT;
        } else if ("from".equals(parts[3])) {
            return LocationDescription.FROM;
        } else {
            return LocationDescription.BETWEEN;
        }
    }

    private static Pair parsePair(String[] parts, LocationDescription locationDescription) {
        return switch (locationDescription) {
            case AT -> parsePairOfCoordinates(parts[3]);
            case FROM -> parsePairOfCoordinates(parts[2]);
            case BETWEEN -> new Pair<>(parts[3], parts[5]);
        };
    }

    private static Pair parsePairOfCoordinates(String coordinatesString) {
        String[] parts = coordinatesString.split(",");
        return new Pair<>(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
    }
}
