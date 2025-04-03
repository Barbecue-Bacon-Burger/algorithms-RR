package com.bbb.algorithms;

import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Dijkstra {
    public Integer calculateShortestDistance(List<List<Edge>> graph, int sourceVertex, int targetVertex) {
        int vertexCount = graph.size();
        if (vertexCount == 0) {
            return 0;
        }
        int[] distances = new int[vertexCount];
        // Initialize all distances to "infinity"
        Arrays.fill(distances, Integer.MAX_VALUE);
        distances[sourceVertex] = 0;

        PriorityQueue<Node> priorityQueue = new PriorityQueue<>();
        priorityQueue.add(new Node(sourceVertex, 0));

        while (!priorityQueue.isEmpty()) {
            Node currentNode = priorityQueue.poll();
            int currentVertex = currentNode.getVertex();

            // Skip processing if the current distance is greater than the stored distance
            if (currentNode.getDistance() > distances[currentVertex]) {
                continue;
            }

            // Iterate over all adjacent edges
            for (Edge edge : graph.get(currentVertex)) {
                int adjacentVertex = edge.getTarget();
                int weight = edge.getWeight();
                // Relaxation step: update distance if a shorter path is found
                if (distances[currentVertex] + weight < distances[adjacentVertex]) {
                    distances[adjacentVertex] = distances[currentVertex] + weight;
                    priorityQueue.add(new Node(adjacentVertex, distances[adjacentVertex]));
                }
            }
        }
        // Return null if the target vertex is unreachable, otherwise return the shortest distance
        return distances[targetVertex] == Integer.MAX_VALUE ? null : distances[targetVertex];
    }

    private static class Node implements Comparable<Node> {
        private final int vertex;
        private final int distance;

        public Node(int vertex, int distance) {
            this.vertex = vertex;
            this.distance = distance;
        }

        public int getVertex() {
            return vertex;
        }

        public int getDistance() {
            return distance;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.distance, other.distance);
        }
    }

    static class Edge {
        private final int target;
        private final int weight;

        public Edge(int target, int weight) {
            this.target = target;
            this.weight = weight;
        }

        public int getTarget() {
            return target;
        }

        public int getWeight() {
            return weight;
        }
    }
}
