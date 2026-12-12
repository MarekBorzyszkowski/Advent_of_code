package marek.projects;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

    private final static String SHOVEL_SEARCHED_LOCATION = "SHOVEL";
    private final static String X_SEARCHED_LOCATION = "X";

    static void main() throws IOException {
        List<String> lines = readInputFile("input");
        Map<String, Location> locations = parseInputFile(lines);
        Pair<Integer, Integer> shovelCoordinates = findCoordinates(locations, SHOVEL_SEARCHED_LOCATION);
        System.out.println(shovelCoordinates);

        Pair<Integer, Integer> xCoordinates = findCoordinates(locations, X_SEARCHED_LOCATION);
        System.out.println(xCoordinates);
    }

    static ArrayList<String> readInputFile(String filename) throws IOException {
        ClassLoader classLoader = Main.class.getClassLoader();
        URL resource = classLoader.getResource(filename);
        assert resource != null;
        Path path = Path.of(resource.getFile());
        return new ArrayList<>(Files.readAllLines(path));
    }

    static Map<String, Location> parseInputFile(List<String> lines) {
        return lines.stream()
                .map(Main::parseInputLine)
                .collect(Collectors.groupingBy(Location::getName, Collectors.toList()))
                .entrySet()
                .stream()
                .filter(e -> e.getValue().size() == 1)
                .collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue().getFirst()));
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

    static Pair<Integer, Integer> findCoordinates(Map<String, Location> locations, String searchedItem) {
        Location location = locations.get(searchedItem);
        if (location.getCoordinates() != null) {
            return location.getCoordinates();
        }
        if (location.getLocationDescription() == LocationDescription.FROM) {
            Pair<Integer, Integer> fromCoordinates = findCoordinates(locations, location.getFromLocation());
            location.setCoordinatesFromLocation(fromCoordinates);
        } else {
            Pair<Integer, Integer> firstCoordinates = findCoordinates(locations, location.getBetweenLocations().left());
            Pair<Integer, Integer> secondCoordinates = findCoordinates(locations, location.getBetweenLocations().right());
            Pair<Integer, Integer> locationCoordinates = new Pair<>(
                    (firstCoordinates.left() + secondCoordinates.left()) / 2,
                    (firstCoordinates.right() + secondCoordinates.right()) / 2
            );
            location.setCoordinates(locationCoordinates);
        }
        return location.getCoordinates();
    }
}
