package com.bbb.algorithms.graph.search;

import com.bbb.algorithms.graph.Graph;
import com.bbb.algorithms.graph.exception.BFSSearchException;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class BFSSearch extends FriendSearch {
    public BFSSearch(Graph graph) {
        super(graph);
    }

    @Override
    public boolean areFriendsConnected(String start, String toFind) {
        if (!graph.getTable().containsKey(start)) {
            throw new BFSSearchException("Start point doesn't exist in the graph");
        }
        if (start.contains(toFind)) {
            return true;
        }
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.offer(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            // Get the list of friends for the current vertex
            List<String> friends = graph.getTable().get(current);
            if (friends != null) {
                for (String friend : friends) {
                    if (friend.equals(toFind)) {
                        return true;
                    }
                    if (!visited.contains(friend)) {
                        visited.add(friend);
                        queue.offer(friend);
                    }
                }
            }
        }
        return false;
    }
}
