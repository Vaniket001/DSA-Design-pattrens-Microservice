package com.project.graph;

import java.util.*;

class Edge {
    int destination;
    int weight;
    
    public Edge(int destination, int weight) {
        this.destination = destination;
        this.weight = weight;
    }
}

public class WeightedGraphAdjacencyList {
    private int vertices;
    private LinkedList<Edge>[] adjList;
    private boolean isDirected;

    public WeightedGraphAdjacencyList(int vertices, boolean isDirected) {
        this.vertices = vertices;
        this.isDirected = isDirected;
        adjList = new LinkedList[vertices];
        
        for (int i = 0; i < vertices; i++) {
            adjList[i] = new LinkedList<>();
        }
    }

    // Add weighted edge
    public void addEdge(int source, int destination, int weight) {
        adjList[source].add(new Edge(destination, weight));
        if (!isDirected) {
            adjList[destination].add(new Edge(source, weight));
        }
    }

    // Print graph with weights
    public void printGraph() {
        for (int i = 0; i < vertices; i++) {
            System.out.print("Vertex " + i + " connected to: ");
            for (Edge edge : adjList[i]) {
                System.out.print(edge.destination + "(" + edge.weight + ") ");
            }
            System.out.println();
        }
    }

    // Get neighbors with weights
    public List<Edge> getNeighbors(int vertex) {
        return adjList[vertex];
    }
}
