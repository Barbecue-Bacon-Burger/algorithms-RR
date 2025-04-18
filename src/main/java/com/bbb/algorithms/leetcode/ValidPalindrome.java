package com.bbb.algorithms.leetcode;

public class ValidPalindrome {
    public boolean isPalindromeV1(String s) {
        StringBuilder filtered = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (Character.isLetter(ch) || Character.isDigit(ch)) {
                filtered.append(toLowerCase(ch));
            }
        }

        char[] result = filtered.toString().toCharArray();
        int rightPosition = result.length - 1;
        for (int i = 0; i < result.length; i++) {
            if (result[i] != result[rightPosition - i]) {
                return false;
            }
        }
        return true;
    }

    public boolean isPalindromeV2(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }

            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            if (toLowerCase(s.charAt(left)) != toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    private char toLowerCase(char c) {
        return Character.toLowerCase(c);
    }
}
