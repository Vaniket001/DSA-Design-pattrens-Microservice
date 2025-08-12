package com.project.graph;

public class Main {
    public static void main(String[] args) {
        // Create an undirected graph with 5 vertices
        Graph graph = new Graph(5, false);
        
        // Add edges
        graph.addEdge(0, 1);
        graph.addEdge(0, 4);
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        
        // Print adjacency matrix
        graph.printMatrix();
        
        // Perform traversals
        graph.bfs(0);
        graph.dfs(0);
        
        // Get neighbors of vertex 1
        System.out.println("Neighbors of vertex 1: " + graph.getNeighbors(1));
        
        // Create a directed weighted graph
        Graph directedGraph = new Graph(4, true);
        directedGraph.addEdge(0, 1, 5);
        directedGraph.addEdge(0, 2, 3);
        directedGraph.addEdge(1, 2, 2);
        directedGraph.addEdge(2, 0, 8);
        directedGraph.addEdge(2, 3, 1);
        directedGraph.addEdge(3, 3, 7);
        
        directedGraph.printMatrix();
        directedGraph.calculateDegrees();
    }
}
