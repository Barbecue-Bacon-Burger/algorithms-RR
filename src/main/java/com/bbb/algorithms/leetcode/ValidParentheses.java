package com.bbb.algorithms.leetcode;

import java.util.Stack;

public class ValidParentheses {
    public boolean isValid(String s) {
        Stack<Character> openBrackets = new Stack<>();

        if (s.length() == 1) {
            return false;
        }

        for (int i = 0; i < s.length(); i++) {
            char currentSymbol = s.charAt(i);

            if (isOpeningBracket(currentSymbol)) {
                openBrackets.push(currentSymbol);
            } else {
                if (openBrackets.isEmpty()) {
                    return false;
                }
                char lastOpenBracket = openBrackets.pop();
                if (!isMatchingPair(lastOpenBracket, currentSymbol)) {
                    return false;
                }
            }
        }
        return openBrackets.isEmpty();
    }

    private boolean isOpeningBracket(char ch) {
        return switch (ch) {
            case '(', '{', '[' -> true;
            default -> false;
        };
    }

    private boolean isMatchingPair(char open, char close) {
        return switch (close) {
            case ')' -> open == '(';
            case '}' -> open == '{';
            case ']' -> open == '[';
            default -> false;
        };
    }
}
