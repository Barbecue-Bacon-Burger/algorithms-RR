package com.bbb.algorithms;

import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Stack;


class Edge {
    int target;  // target vertex of the edge
    int weight;  // weight of the edge

    public Edge(int target, int weight) {
        this.target = target;
        this.weight = weight;
    }
}

public class Dijkstra {

    public void dijkstra(List<List<Edge>> graph, int source) {
        int n = graph.size();
        int[] distances = new int[n];
        int[] previous = new int[n]; // array to store the previous vertex in the shortest path
        Arrays.fill(distances, Integer.MAX_VALUE);
        Arrays.fill(previous, -1); // -1 indicates no predecessor
        distances[source] = 0;
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(source, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int u = current.vertex;

            // If the current distance is greater than the stored distance, skip this node
            if (current.distance > distances[u]) {
                continue;
            }

            // Iterate over all adjacent edges
            for (Edge edge : graph.get(u)) {
                int v = edge.target;
                int weight = edge.weight;
                // Relaxation step
                if (distances[u] + weight < distances[v]) {
                    distances[v] = distances[u] + weight;
                    previous[v] = u; // update predecessor for vertex v
                    pq.add(new Node(v, distances[v]));
                }
            }
        }

        // Output the shortest paths and the routes
        System.out.println("Shortest paths from vertex " + source + ":");
        for (int i = 0; i < n; i++) {
            if (distances[i] == Integer.MAX_VALUE) {
                System.out.println("Vertex " + i + " is unreachable from vertex " + source);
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
        int current = vertex;
        // Reconstruct the path backwards using the predecessor array
        while (current != -1) {
            stack.push(current);
            current = previous[current];
        }
        // Print the path in order from source to destination
        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
            if (!stack.isEmpty()) {
                System.out.print(" -> ");
            }
        }
    }

    // Node class used in the priority queue for Dijkstra's algorithm
    static class Node implements Comparable<Node> {
        int vertex;
        int distance;

        public Node(int vertex, int distance) {
            this.vertex = vertex;
            this.distance = distance;
        }

        // Compare nodes by their distance for priority queue ordering
        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.distance, other.distance);
        }
    }
}
