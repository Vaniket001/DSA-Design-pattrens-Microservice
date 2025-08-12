package com.project.graph;

public class AdjacencyListMain {
    public static void main(String[] args) {
        // Unweighted undirected graph
        GraphAdjacencyList unweighted = new GraphAdjacencyList(5, false);
        unweighted.addEdge(0, 1);
        unweighted.addEdge(0, 4);
        unweighted.addEdge(1, 2);
        unweighted.addEdge(1, 3);
        unweighted.addEdge(1, 4);
        unweighted.addEdge(2, 3);
        unweighted.addEdge(3, 4);
        System.out.println("Unweighted Graph:");
        unweighted.printGraph();

        // Weighted directed graph
        WeightedGraphAdjacencyList weighted = new WeightedGraphAdjacencyList(4, true);
        weighted.addEdge(0, 1, 5);
        weighted.addEdge(0, 2, 3);
        weighted.addEdge(1, 2, 2);
        weighted.addEdge(2, 0, 8);
        weighted.addEdge(2, 3, 1);
        System.out.println("\nWeighted Directed Graph:");
        weighted.printGraph();
    }
}