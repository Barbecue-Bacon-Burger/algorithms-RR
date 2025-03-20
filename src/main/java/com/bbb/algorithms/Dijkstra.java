package com.bbb.algorithms;

import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Stack;

public class Dijkstra {
    public void runDijkstra(List<List<Edge>> graph, int sourceVertex) {
        int vertexCount = graph.size();
        int[] distances = new int[vertexCount];
        int[] previous = new int[vertexCount]; // array to store the previous vertex in the shortest path
        Arrays.fill(distances, Integer.MAX_VALUE);
        Arrays.fill(previous, -1); // -1 indicates no predecessor
        distances[sourceVertex] = 0;
        PriorityQueue<Node> priorityQueue = new PriorityQueue<>();
        priorityQueue.add(new Node(sourceVertex, 0));

        while (!priorityQueue.isEmpty()) {
            Node currentNode = priorityQueue.poll();
            int currentVertex = currentNode.getVertex();

            // If the current distance is greater than the stored distance, skip this node
            if (currentNode.distance > distances[currentVertex]) {
                continue;
            }

            // Iterate over all adjacent edges
            for (Edge edge : graph.get(currentVertex)) {
                int adjacentVertex = edge.getTarget();
                int weight = edge.getWeight();
                // Relaxation step
                if (distances[currentVertex] + weight < distances[adjacentVertex]) {
                    distances[adjacentVertex] = distances[currentVertex] + weight;
                    previous[adjacentVertex] = currentVertex; // update predecessor for vertex v
                    priorityQueue.add(new Node(adjacentVertex, distances[adjacentVertex]));
                }
            }
        }

        // Output the shortest paths and the routes
        System.out.println("Shortest paths from vertex " + sourceVertex + ":");
        for (int i = 0; i < vertexCount; i++) {
            if (distances[i] == Integer.MAX_VALUE) {
                System.out.println("Vertex " + i + " is unreachable from vertex " + sourceVertex);
            } else {
                System.out.print("Path to vertex " + i + " (Distance: " + distances[i] + "): ");
                printPath(i, previous);
                System.out.println();
            }
        }
    }

    // Helper method to print the path from the source to the given vertex using the previous array
    private void printPath(int vertex, int[] previous) {
        Stack<Integer> stack = new Stack<>();
        // Reconstruct the path backwards using the predecessor array
        while (vertex != -1) {
            stack.push(vertex);
            vertex = previous[vertex];
        }
        // Print the path in order from source to destination
        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
            if (!stack.isEmpty()) {
                System.out.print(" -> ");
            }
        }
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
