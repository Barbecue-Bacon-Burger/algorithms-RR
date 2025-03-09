package com.bbb.algorithms;

public class Recursion {
    public static void showAllValues(TreeMaker root) {
        if (root != null) {
            showAllValues(root.getLeft());
            System.out.println(root.value);
            showAllValues(root.getRight());
        }
    }

    public static int sumAllTreeValues(TreeMaker root) {
        if (root == null) {
            return 0;
        } else {
            return root.value + sumAllTreeValues(root.getLeft()) + sumAllTreeValues(root.getRight());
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
