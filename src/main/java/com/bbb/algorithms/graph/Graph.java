package com.bbb.algorithms.graph;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Graph {

    private final Map<String, List<String>> table = new HashMap<>();

    public void addFriendList(String key, List<String> friends) {
        if (!table.containsKey(key)) {
            table.put(key, friends);
        }
    }

    public Map<String, List<String>> getTable() {
        return table;
    }
}
