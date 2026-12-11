package marek.projects;

public record AirfieldLight(int id, AirfieldLight up, AirfieldLight down, AirfieldLight left, AirfieldLight right) {

    public final static AirfieldLight EMPTY = new AirfieldLight(-1, null, null, null, null);
}
