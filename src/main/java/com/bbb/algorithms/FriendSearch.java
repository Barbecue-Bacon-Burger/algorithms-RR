package com.bbb.algorithms;

import java.util.*;

public abstract class FriendSearch {
    protected Graph graph;

    public FriendSearch(Graph graph) {
        this.graph = graph;
    }

    public abstract boolean areFriendsConnected(String start, String toFind);
}


