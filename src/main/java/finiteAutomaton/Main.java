package finiteAutomaton;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FiniteAutomaton automaton = new FiniteAutomaton();

        System.out.println("=== Finite Automaton (Search for 'TEST') ===");
        System.out.println("Введіть рядок для перевірки (або 'exit' для виходу):");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            State result = automaton.process(input);

            System.out.println("Кінцевий стан: " + result);
            if (result == State.F) {
                System.out.println("Слово 'TEST' знайдено!");
            } else {
                System.out.println("Слово 'TEST' не знайдено");
            }
        }

        scanner.close();
    }
}