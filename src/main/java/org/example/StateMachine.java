package org.example;

public class StateMachine {

    public String process(String input) {
        String state = "S";

        if (input == null) {
            return state;
        }

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            state = nextState(state, c);
        }

        return state;
    }

    private String nextState(String state, char c) {
        switch (state) {
            case "S":
                if (c == 'T') {
                    return "1";
                }
                return "S";
            case "1":
                if (c == 'E') {
                    return "2";
                }
                if (c == 'T') {
                    return "1";
                }
                return "S";
            case "2":
                if (c == 'S') {
                    return "3";
                }
                if (c == 'T') {
                    return "1";
                }
                return "S";
            case "3":
                if (c == 'T') {
                    return "F";
                }
                return "S";
            case "F":
                return "F";
            default:
                return "S";
        }
    }
}
