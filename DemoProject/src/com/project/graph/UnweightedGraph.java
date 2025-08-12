package com.project.graph;

public class UnweightedGraph {
	
    private int vertices;
    private int[][] adjMatrix;

    public UnweightedGraph(int vertices) {
        this.vertices = vertices;
        this.adjMatrix = new int[vertices][vertices];
    }

    // Add edge between v1 and v2 (undirected)
    public void addEdge(int v1, int v2) {
        adjMatrix[v1][v2] = 1;
        adjMatrix[v2][v1] = 1; // For directed graph, omit this line
    }

    // Remove edge
    public void removeEdge(int v1, int v2) {
        adjMatrix[v1][v2] = 0;
        adjMatrix[v2][v1] = 0;
    }

    // Print matrix
    public void printMatrix() {
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                System.out.print(adjMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}