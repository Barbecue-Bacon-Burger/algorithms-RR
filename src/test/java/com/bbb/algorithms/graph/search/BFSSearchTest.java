package com.bbb.algorithms.graph.search;

import com.bbb.algorithms.graph.Graph;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import com.bbb.algorithms.graph.exception.BFSSearchException;

import java.util.List;
import java.util.Map;

class BFSSearchTest extends AbstractSearchTest {
    @Override
    protected FriendSearch getSearch(Graph graph) {
        return new BFSSearch(graph);
    }

    @ParameterizedTest
    @MethodSource("com.bbb.algorithms.graph.search.AbstractSearchTest#provideGraphTestCases")
    void bfsSearchTest(Map<String, List<String>> table, String start, String toFind, boolean expected) {
        assertSearch(table, start, toFind, expected);
    }

    @Test
    void throwErrorTest() {
        assertError(BFSSearchException.class);
    }
}
