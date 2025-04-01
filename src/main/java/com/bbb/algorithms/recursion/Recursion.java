package com.bbb.algorithms.recursion;

public class Recursion {
    public static int sumAllTreeValues(TreeMaker root) {
        if (root == null) {
            return 0;
        } else {
            return root.getValue() + sumAllTreeValues(root.getLeft()) + sumAllTreeValues(root.getRight());
        }
    }

    public static int sumAllArrValues(int[] values, Integer position) {
        if (values.length == position) {
            return 0;
        } else {
            return values[position] + sumAllArrValues(values, position + 1);
        }
    }
}
