package com.bbb.algorithms.recursion;

public class TreeMaker {
    private final int value;
    private TreeMaker left;
    private TreeMaker right;

    private TreeMaker(int value) {
        this.value = value;
    }

    public static TreeMaker makeTree() {
        TreeMaker root = new TreeMaker(1);
        root.left = new TreeMaker(22);
        root.right = new TreeMaker(33);

        root.left.left = new TreeMaker(44);
        root.left.right = new TreeMaker(55);

        root.right.left = new TreeMaker(66);
        root.right.right = new TreeMaker(77);

        return root;
    }

    public int getValue() {
        return value;
    }

    public TreeMaker getLeft() {
        return left;
    }

    public TreeMaker getRight() {
        return right;
    }
}
