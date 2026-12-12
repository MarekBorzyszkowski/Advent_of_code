package marek.projects;

public record AirfieldLight(int id) {

    public final static AirfieldLight EMPTY = new AirfieldLight(-1);
}
