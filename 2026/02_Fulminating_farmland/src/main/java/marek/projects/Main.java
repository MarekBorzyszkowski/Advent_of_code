package marek.projects;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.stream.Gatherer;
import java.util.stream.Gatherers;

public class Main {
    static void main() throws IOException {
        String filename = "input";
        String program = readInputFile(filename);
        String pattern = "roygbv";

        int numberOfSteps = getNumberOfSteps(pattern, program);
        System.out.println("Result of given program = " + numberOfSteps);


    }

    static int getNumberOfSteps(String pattern, String program) {
        Stepper stepper = new Stepper(pattern);
        String programWithInitialElement = pattern.charAt(0) + program;
        return programWithInitialElement.chars()
                .mapToObj(c -> (char) c)
                .gather(Gatherers.windowSliding(2))
                .reduce(
                        0,
                        (a, b) -> a + stepper.countSteps(b.get(0), b.get(1)),
                        Integer::sum
                );
    }

    static String readInputFile(String filename) throws IOException {
        ClassLoader classLoader = Main.class.getClassLoader();
        URL resource = classLoader.getResource(filename);
        assert resource != null;
        Path path = Path.of(resource.getFile());
        return Files.readString(path);
    }
}
