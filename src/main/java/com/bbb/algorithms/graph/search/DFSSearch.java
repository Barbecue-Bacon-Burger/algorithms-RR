package com.bbb.algorithms.graph.search;

import com.bbb.algorithms.graph.Graph;
import com.bbb.algorithms.graph.exception.DFSSearchException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DFSSearch extends FriendSearch {
    public DFSSearch(Graph graph) {
        super(graph);
    }

    @Override
    public boolean areFriendsConnected(String start, String toFind) {
        return areFriendsConnected(start, toFind, new HashSet<>());
    }

    private boolean areFriendsConnected(String start, String toFind, Set<String> visited) {
        if (!graph.getTable().containsKey(start)) {
            throw new DFSSearchException("Start point doesn't exist in the graph");
        }
        if (start.contains(toFind)) {
            return true;
        }
        List<String> friends = graph.getTable().get(start);
        // Checking to see if any of the friends are the person we're looking for.
        for (String friend : friends) {
            if (friend.equals(toFind)) {
                return true;
            }
        }
        // Recursive bypass
        for (String friend : friends) {
            if (!visited.contains(friend)) {
                visited.add(friend);
                if (areFriendsConnected(friend, toFind, visited)) {
                    return true;
                }
            }
        }
        return false;
    }
}
