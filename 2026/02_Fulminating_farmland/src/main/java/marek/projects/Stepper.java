package marek.projects;

public class Stepper {

    private final String pattern;

    public Stepper(String pattern) {
        this.pattern = pattern;
    }

    public int countSteps(char start, char end) {
        int distance = pattern.indexOf(end) - pattern.indexOf(start);
        return distance <= 0 ? distance + pattern.length() : distance;
    }
}
