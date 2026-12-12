package marek.projects;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void parseInputLine() {
        String input1 = "A is at -234,-123";
        String input2 = "B is 234,123 from A";
        String input3 = "C is between A and B";

        Location location1 = Main.parseInputLine(input1);
        Location location2 = Main.parseInputLine(input2);
        Location location3 = Main.parseInputLine(input3);

        assertNotNull(location1);
        assertNotNull(location2);
        assertNotNull(location3);

        assertEquals("A", location1.getName());
        assertEquals("B", location2.getName());
        assertEquals("C", location3.getName());

        assertEquals(LocationDescription.AT, location1.getLocationDescription());
        assertEquals(LocationDescription.FROM, location2.getLocationDescription());
        assertEquals(LocationDescription.BETWEEN, location3.getLocationDescription());

        assertEquals(new Pair<>(-234,-123), location1.getCoordinates());
        assertEquals(new Pair<>(234,123), location2.getFromVector());
        assertEquals(new Pair<>("A", "B"), location3.getBetweenLocations());
    }
}