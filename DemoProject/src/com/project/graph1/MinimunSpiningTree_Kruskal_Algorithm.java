package com.project.graph1;

import java.util.Arrays;
import java.util.PriorityQueue;

class MinimunSpiningTree_Kruskal_Algorithm {
    static class Edge {
        int src, dest, weight;
        Edge(int src, int dest, int weight) {
            this.src = src;
            this.dest = dest;
            this.weight = weight;
        }
    }

    public static void main(String[] args) {
        // Input: Adjacency matrix of the graph
        int[][] graph = {
            {0, 2, 0, 6, 0},
            {2, 0, 3, 8, 5},
            {0, 3, 0, 0, 7},
            {6, 8, 0, 0, 9},
            {0, 5, 7, 9, 0}
        };

        int V = graph.length; // Number of vertices
        PriorityQueue<Edge> edges = new PriorityQueue<>((a, b) -> a.weight - b.weight);

        // Convert adjacency matrix to edges
        for (int i = 0; i < V; i++) {
            for (int j = i + 1; j < V; j++) {
                if (graph[i][j] != 0) {
                    edges.add(new Edge(i, j, graph[i][j]));
                }
            }
        }

        // Kruskal's Algorithm
        int[] parent = new int[V];
        Arrays.fill(parent, -1);
        int mstCost = 0;
        int edgesUsed = 0;

        System.out.println("Edges in the MST:");
        while (edgesUsed < V - 1 && !edges.isEmpty()) {
            Edge edge = edges.poll();
            int rootSrc = find(parent, edge.src);
            int rootDest = find(parent, edge.dest);

            if (rootSrc != rootDest) {
                System.out.println(edge.src + " - " + edge.dest + " : " + edge.weight);
                mstCost += edge.weight;
                union(parent, rootSrc, rootDest);
                edgesUsed++;
            }
        }

        System.out.println("Total MST Cost: " + mstCost);
    }

    private static int find(int[] parent, int x) {
        if (parent[x] == -1) return x;
        return parent[x] = find(parent, parent[x]); // Path compression
    }

    private static void union(int[] parent, int x, int y) {
        parent[x] = y;
    }
}