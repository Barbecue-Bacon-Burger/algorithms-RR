package com.bbb.algorithms;

class DynamicProgramming {
    static public int getMaxSubstringLen(String mainString, String otherString) {
        int colsLen = mainString.length();
        int rowsLen = otherString.length();
        int[][] table = new int[colsLen][rowsLen];
        int maxLength = 0;

        for (int i = 0; i < colsLen; i++) {
            for (int j = 0; j < rowsLen; j++) {
                if (mainString.charAt(i) == otherString.charAt(j)) {
                    if (i == 0 || j == 0) {
                        // Если на границе таблицы, устанавливаем 1
                        table[i][j] = 1;
                    } else {
                        // иначе берем значение из предыдущей диагонали и увеличиваем на 1
                        table[i][j] = table[i - 1][j - 1] + 1;
                    }
                    if (table[i][j] > maxLength) {
                        maxLength = table[i][j];
                    }
                } else {
                    table[i][j] = 0;
                }
            }
        }
        return maxLength;
    }
}
