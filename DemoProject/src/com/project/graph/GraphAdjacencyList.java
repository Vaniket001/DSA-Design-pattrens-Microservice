package com.project.graph;

import java.util.*;

public class GraphAdjacencyList {
    private int vertices;
    private LinkedList<Integer>[] adjList;
    private boolean isDirected;

    public GraphAdjacencyList(int vertices, boolean isDirected) {
        this.vertices = vertices;
        this.isDirected = isDirected;
        adjList = new LinkedList[vertices];
        
        for (int i = 0; i < vertices; i++) {
            adjList[i] = new LinkedList<>();
        }
    }

    // Add edge
    public void addEdge(int source, int destination) {
        adjList[source].add(destination);
        if (!isDirected) {
            adjList[destination].add(source); // For undirected graphs
        }
    }

    // Remove edge
    public void removeEdge(int source, int destination) {
        adjList[source].remove((Integer) destination);
        if (!isDirected) {
            adjList[destination].remove((Integer) source);
        }
    }

    // Print graph
    public void printGraph() {
        for (int i = 0; i < vertices; i++) {
            System.out.print("Vertex " + i + " connected to: ");
            for (Integer neighbor : adjList[i]) {
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }
    }

    // Get neighbors
    public List<Integer> getNeighbors(int vertex) {
        return adjList[vertex];
    }
}
