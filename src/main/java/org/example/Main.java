package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StateMachine sm = new StateMachine();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть рядок: ");
        String input = scanner.nextLine();

        String result = sm.process(input);
        System.out.println("Кінцевий стан: " + result);
    }
}