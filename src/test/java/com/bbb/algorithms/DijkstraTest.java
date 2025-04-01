package com.bbb.algorithms;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class DijkstraTest {
    private Dijkstra dijkstra;

    @BeforeEach
    void setUp() {
        dijkstra = new Dijkstra();
    }

    @Test
    void noVertexTest() {
        List<List<Dijkstra.Edge>> graph = List.of(); // empty graph
        Integer result = dijkstra.calculateShortestDistance(graph, 0, 0);
        assertEquals(0, result);
    }

    @Test
    void singleVertexTest() {
        List<List<Dijkstra.Edge>> graph = List.of(List.of());
        Integer result = dijkstra.calculateShortestDistance(graph, 0, 0);
        assertEquals(0, result);
    }

    @Test
    void directEdgeTest() {
        List<List<Dijkstra.Edge>> graph = List.of(
                List.of(new Dijkstra.Edge(1, 5)),
                List.of()
        );
        Integer result = dijkstra.calculateShortestDistance(graph, 0, 1);
        assertEquals(5, result);
    }

    @Test
    void unreachableTargetTest() {
        List<List<Dijkstra.Edge>> graph = List.of(
                List.of(),
                List.of()
        );
        Integer result = dijkstra.calculateShortestDistance(graph, 0, 1);
        assertNull(result);
    }

    @Test
    void multiplePathsTest() {
        // Edges: 0->1: 1, 0->2: 5, 1->2: 1, 2->3: 1, 1->3: 4
        List<List<Dijkstra.Edge>> graph = List.of(
                List.of(new Dijkstra.Edge(1, 1), new Dijkstra.Edge(2, 5)),
                List.of(new Dijkstra.Edge(2, 1), new Dijkstra.Edge(3, 4)),
                List.of(new Dijkstra.Edge(3, 1)),
                List.of()
        );
        Integer result = dijkstra.calculateShortestDistance(graph, 0, 3);
        // Expected shortest path: 0->1->2->3 (1 + 1 + 1 = 3)
        assertEquals(3, result);
    }

    @Test
    void cycleGraphTest() {
        // Edges: 0->1: 1, 1->2: 1, 2->0: 1
        List<List<Dijkstra.Edge>> graph = List.of(
                List.of(new Dijkstra.Edge(1, 1)),
                List.of(new Dijkstra.Edge(2, 1)),
                List.of(new Dijkstra.Edge(0, 1))
        );
        Integer result = dijkstra.calculateShortestDistance(graph, 0, 2);
        // Expected distance: 0->1->2 = 2
        assertEquals(2, result);
    }
}
