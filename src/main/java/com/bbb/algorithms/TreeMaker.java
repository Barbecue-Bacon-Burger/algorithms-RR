package com.bbb.algorithms;

public class TreeMaker {
    int value;
    public TreeMaker left;
    public TreeMaker right;

    public TreeMaker(int value) {
        this.value = value;
    }

    public static TreeMaker nakeTree() {
        TreeMaker root = new TreeMaker(1);
        root.left = new TreeMaker(22);
        root.right = new TreeMaker(33);

        root.left.left = new TreeMaker(44);
        root.left.right = new TreeMaker(55);


        root.right.left = new TreeMaker(66);
        root.right.right = new TreeMaker(77);

        return root;
    }
}