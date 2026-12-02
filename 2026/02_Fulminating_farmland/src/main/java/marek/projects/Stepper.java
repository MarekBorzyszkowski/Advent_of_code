package marek.projects;

public class Stepper {

    private final String pattern;

    public Stepper(String pattern) {
        this.pattern = pattern;
    }

    public int countSteps(char start, char end) {
        return pattern.indexOf(end) - pattern.indexOf(start);
    }
}
