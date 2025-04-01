package com.bbb.algorithms.graph.search;

import com.bbb.algorithms.graph.Graph;
import com.bbb.algorithms.graph.exception.BFSSearchException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.provider.Arguments;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public abstract class AbstractSearchTest {
    protected abstract FriendSearch getSearch(Graph graph);

    protected void assertSearch(Map<String, List<String>> table, String start, String toFind, boolean expected) {
        Graph graph = new Graph();
        for (Map.Entry<String, List<String>> entry : table.entrySet()) {
            graph.addFriendList(entry.getKey(), entry.getValue());
        }
        FriendSearch search = getSearch(graph);
        boolean result = search.areFriendsConnected(start, toFind);

        Assertions.assertEquals(expected, result);
    }

    protected void assertError() {
        Graph graph = new Graph();
        Map<String, List<String>> importNames = new HashMap<String, List<String>>() {{
            put("Alice", Arrays.asList("Bob"));
            put("Bob", Arrays.asList("Charlie"));
            put("Charlie", Arrays.asList("Bob"));
        }};
        for (Map.Entry<String, List<String>> entry : importNames.entrySet()) {
            graph.addFriendList(entry.getKey(), entry.getValue());
        }
        FriendSearch search = getSearch(graph);

        Assertions.assertThrows(BFSSearchException.class, () -> {
            search.areFriendsConnected("Rex", "Flex");
        });
    }

    protected static Stream<Arguments> provideGraphTestCases() {
        return Stream.of(
                // Test 1: Linear graph: "Alice" -> "Bob", "Bob" -> "Charlie". There is a path from "Alice" to "Charlie".
                Arguments.of(
                        new HashMap<String, List<String>>() {{
                            put("Alice", Arrays.asList("Bob"));
                            put("Bob", Arrays.asList("Charlie"));
                            put("Charlie", Collections.emptyList());
                        }},
                        "Alice", "Charlie", true
                ),
                // Test 2: Linear graph: "Alice" -> "Bob", "Bob" -> "Charlie". There is no path from "Alice" to "David".
                Arguments.of(
                        new HashMap<String, List<String>>() {{
                            put("Alice", Arrays.asList("Bob"));
                            put("Bob", Arrays.asList("Charlie"));
                            put("Charlie", Collections.emptyList());
                        }},
                        "Alice", "David", false
                ),
                // Test 3: Graph with a cycle: "Alice" -> {"Bob", "Charlie"}, "Bob" -> {"David"}, "Charlie" -> {"Alice", "David"}, "David" has no friends.
                Arguments.of(
                        new HashMap<String, List<String>>() {{
                            put("Alice", Arrays.asList("Bob", "Charlie"));
                            put("Bob", Arrays.asList("David"));
                            put("Charlie", Arrays.asList("Alice", "David"));
                            put("David", Collections.emptyList());
                        }},
                        "Alice", "David", true
                ),
                // Test 4: In the same graph, verify that there is no path from "David" to "Alice".
                Arguments.of(
                        new HashMap<String, List<String>>() {{
                            put("Alice", Arrays.asList("Bob", "Charlie"));
                            put("Bob", Arrays.asList("David"));
                            put("Charlie", Arrays.asList("Alice", "David"));
                            put("David", Collections.emptyList());
                        }},
                        "David", "Alice", false
                ),
                // Test 5: Graph with multiple paths:
                // "Alice" -> {"Bob", "Charlie"}, "Bob" -> {"Eve"}, "Charlie" -> {"David", "Eve"}, "David" -> {"Frank"},
                // "Eve" and "Frank" are isolated vertices. There is a path from "Alice" to "Frank".
                Arguments.of(
                        new HashMap<String, List<String>>() {{
                            put("Alice", Arrays.asList("Bob", "Charlie", "Howard"));
                            put("Bob", Arrays.asList("Eve"));
                            put("Charlie", Arrays.asList("David", "Eve"));
                            put("David", Arrays.asList("Frank"));
                            put("Eve", Collections.emptyList());
                            put("Frank", Collections.emptyList());
                        }},
                        "Alice", "Frank", true
                ),
                // Test 6: Isolated vertex: "Alice" has no friends.
                Arguments.of(
                        new HashMap<String, List<String>>() {{
                            put("Alice", Collections.emptyList());
                        }},
                        "Alice", "Bob", false
                ),
                // Test 7: Start name is equal to the one you are looking for
                Arguments.of(
                        new HashMap<String, List<String>>() {{
                            put("Alice", Collections.emptyList());
                        }},
                        "Alice", "Alice", true
                ),
                // Test 8: This test verifies that DFS’s !visited check prevents revisiting 'Charlie'
                // when searching from 'Alice' for 'David', resulting in false
                Arguments.of(
                        new HashMap<String, List<String>>() {{
                            put("Alice", Arrays.asList("Bob", "Charlie"));
                            put("Bob", Arrays.asList("Charlie"));
                            put("Charlie", Collections.emptyList());
                        }},
                        "Alice", "David", false
                )
        );
    }
}
