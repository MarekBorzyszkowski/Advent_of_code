package marek.projects;

import java.util.*;
import java.util.function.Function;

public class Main {

    static final List<Function<Integer, Integer>> buttons = List.of(
            x -> multiplyA(x, 7),
            x -> multiplyA(x, 5),
            x -> backspace(x),
            x -> switchAToB(x, 1, 9),
            x -> switchAToB(x, 0, 2),
            x -> appendA(x, 9),
            x -> appendA(x, 7),
            x -> octal(x),
            x -> divideA(x, 2),
            x -> x
    );

    static void main() {
        Set<Integer> possibleResults = new HashSet<>();
        for (int i = 0; i < buttons.size(); i++) {
            for (int j = 0; j < buttons.size(); j++) {
                for (int k = 0; k < buttons.size(); k++) {
                    possibleResults.add(
                            buttons.get(i).apply(
                                    buttons.get(j).apply(
                                            buttons.get(k).apply(0)
                                    )
                            )
                    );
                }
            }
        }
        System.out.println(possibleResults.stream().reduce(0, Integer::sum));

        Set<Integer> possibleResultsTask2 = createPossibleResultsTask2(buttons);
        System.out.println(possibleResultsTask2.stream().reduce(0, Integer::sum));
    }

    static Set<Integer> createPossibleResultsTask2(List<Function<Integer, Integer>> availableButtons) {
        Set<Integer> possibleResultsTask2 = new HashSet<>();
        Queue<Integer> toCheckQueue = new LinkedList<>();
        toCheckQueue.add(0);
        while (!toCheckQueue.isEmpty()) {
            int currentValue = toCheckQueue.poll();
            for (Function<Integer, Integer> button : availableButtons) {
                int nextValue = button.apply(currentValue);
                if (nextValue < 10000 && !possibleResultsTask2.contains(nextValue)) {
                    possibleResultsTask2.add(nextValue);
                    toCheckQueue.add(nextValue);
                }
            }
        }
        return possibleResultsTask2;
    }

    static int appendA(int currentValue, int A) {
        return 10 * currentValue + A;
    }

    static int multiplyA(int currentValue, int A) {
        return currentValue * A;
    }

    static int divideA(int currentValue, int A) {
        return currentValue / A;
    }

    static int switchAToB(int currentValue, int A, int B) {
        return Integer.parseInt(
                String.valueOf(currentValue)
                        .replace(String.valueOf(A), String.valueOf(B))
        );
    }

    static int octal(int currentValue) {
        return Integer.parseInt(Integer.toOctalString(currentValue));
    }

    static int backspace(int currentValue) {
        return currentValue / 10;
    }
}