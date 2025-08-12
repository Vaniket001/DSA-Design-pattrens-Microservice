package com.project.graph;

import java.util.Arrays;

public class WeightedGraph {
    private int vertices;
    private int[][] adjMatrix;

    public WeightedGraph(int vertices) {
        this.vertices = vertices;
        this.adjMatrix = new int[vertices][vertices];
        // Initialize with "infinity" for no connection
        for (int i = 0; i < vertices; i++) {
            Arrays.fill(adjMatrix[i], Integer.MAX_VALUE);
            adjMatrix[i][i] = 0; // Distance to self is 0
        }
    }

    // Add weighted edge
    public void addEdge(int v1, int v2, int weight) {
        adjMatrix[v1][v2] = weight;
        adjMatrix[v2][v1] = weight; // For directed graph, omit this
    }
}
