package com.meness.map524_assignment1;

import java.util.ArrayList;

public class Calculator {
    private ArrayList<String> tokens = new ArrayList<>();

    public void push(String value) {
        tokens.add(value);
    }

    public int calculate() {
        if(tokens.isEmpty())
            return 0;
        int result = Integer.parseInt(tokens.get(0));

        for (int i = 1; i < tokens.size(); i += 2) {
            String op = tokens.get(i);
            int next = Integer.parseInt(tokens.get(i + 1));

            switch (op) {
                case "+":
                    result = result + next;
                    break;
                case "-":
                    result = result - next;
                    break;
                case "*":
                    result = result * next;
                    break;
                case "/":
                    result = result / next;
                    break;
            }
        }
        return result;
    }

    public void clear() {
        tokens.clear();
    }
}
