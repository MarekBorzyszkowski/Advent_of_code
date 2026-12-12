package marek.projects;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void parseConnections_initialManual_properConnectionMap() throws IOException {
        List<String> instructionManual = Main.readInputFile("input");
        Map<Integer, Set<Integer>> connectionsMap = Main.parseConnections(instructionManual);
        assertEquals(expectedConnectionsMap, connectionsMap);
    }

    private static final Map<Integer, Set<Integer>> expectedConnectionsMap = Map.of(
            1, Set.of(2, 4),
            2, Set.of(1, 3, 5),
            3, Set.of(2, 6),
            4, Set.of(1, 5, 7),
            5, Set.of(2, 4, 6, 8),
            6, Set.of(3, 5, 9),
            7, Set.of(4, 8),
            8, Set.of(5, 7, 9),
            9, Set.of(6, 8)
    );

    @Test
    void createAirfieldLightMap() throws IOException {
        List<String> instructionManual = Main.readInputFile("input");
        Map<Integer, Set<Integer>> connectionsMap = Main.parseConnections(instructionManual);
        AirfieldLight[][] airfieldLightMap = Main.createAirfieldLightMap(connectionsMap);
        assertNotNull(airfieldLightMap);
        assertEquals(3, airfieldLightMap.length);
        assertEquals(3, airfieldLightMap[0].length);
        assertEquals(5, airfieldLightMap[1][1].id());
    }
}