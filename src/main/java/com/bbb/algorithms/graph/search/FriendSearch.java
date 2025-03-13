package com.bbb.algorithms.graph.search;

import com.bbb.algorithms.graph.Graph;

public abstract class FriendSearch {
    protected Graph graph;

    public FriendSearch(Graph graph) {
        this.graph = graph;
    }

    public abstract boolean areFriendsConnected(String start, String toFind);
}
