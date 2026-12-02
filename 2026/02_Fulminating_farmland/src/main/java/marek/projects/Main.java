package marek.projects;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    static void main() throws IOException {
        String filename = "input";
        String program = readInputFile(filename);
        String patter = "roygbv";

        int numberOfSteps = getNumberOfSteps(patter, program);
        System.out.println("Result of given program = " + numberOfSteps);


    }

    static int getNumberOfSteps(String patter, String program) {
        Stepper stepper = new Stepper(patter);
        char initialElement = patter.charAt(0);
        int numberOfSteps = 0;
        for (char element : program.toCharArray()) {
            numberOfSteps += stepper.countSteps(initialElement, element);
            initialElement = element;
        }
        return numberOfSteps;
    }

    static String readInputFile(String filename) throws IOException {
        ClassLoader classLoader = Main.class.getClassLoader();
        URL resource = classLoader.getResource(filename);
        assert resource != null;
        Path path = Path.of(resource.getFile());
        return Files.readString(path);
    }
}
