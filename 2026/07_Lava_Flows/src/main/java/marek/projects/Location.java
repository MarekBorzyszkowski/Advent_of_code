package marek.projects;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Location {
    private String name;
    private Pair<Integer, Integer> coordinates;
    private LocationDescription locationDescription;
    private String fromLocation;
    private Pair<Integer, Integer> fromVector;
    private Pair<String, String> betweenLocations;

    public Location(String name, LocationDescription locationDescription, Pair task, String fromLocation) {
        this.name = name;
        this.locationDescription = locationDescription;
        switch (locationDescription){
            case AT:
                this.coordinates = task;
                break;
            case FROM:
                this.fromLocation = fromLocation;
                this.fromVector = task;
                break;
            case BETWEEN:
                this.betweenLocations = task;
                break;
        }
    }

    public void setCoordinatesFromLocation(Pair<Integer, Integer> fromCoordinates) {
        this.coordinates = new Pair<>(
                fromCoordinates.left() + fromVector.left(),
                fromCoordinates.right() + fromVector.right()
        );
    }
}
