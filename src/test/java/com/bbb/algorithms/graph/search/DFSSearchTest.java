package com.bbb.algorithms.graph.search;

import com.bbb.algorithms.graph.Graph;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class DFSSearchTest extends AbstractSearchTest {
    @Override
    protected FriendSearch getSearch(Graph graph) {
        return new DFSSearch(graph);
    }

    @ParameterizedTest
    @MethodSource("provideGraphTestCases")
    void dfsSearchTest(java.util.Map<String, java.util.List<String>> table, String start, String toFind, boolean expected) {
        assertSearch(table, start, toFind, expected);
    }

    @Test
    void throwErrorTest() {
        assertError();
    }
}
