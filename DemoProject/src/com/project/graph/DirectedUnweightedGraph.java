package com.project.graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class DirectedUnweightedGraph {
    private int vertices;
    private int[][] adjMatrix;

    public DirectedUnweightedGraph(int vertices) {
        this.vertices = vertices;
        this.adjMatrix = new int[vertices][vertices];
    }

    // Add directed edge from source to destination
    public void addEdge(int source, int destination) {
        adjMatrix[source][destination] = 1;
    }

    // Remove directed edge
    public void removeEdge(int source, int destination) {
        adjMatrix[source][destination] = 0;
    }

    // Check if edge exists
    public boolean hasEdge(int source, int destination) {
        return adjMatrix[source][destination] == 1;
    }

    // Print adjacency matrix
    public void printMatrix() {
        System.out.println("Adjacency Matrix:");
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                System.out.print(adjMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Get out-neighbors (successors)
    public ArrayList<Integer> getOutNeighbors(int vertex) {
        ArrayList<Integer> neighbors = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            if (adjMatrix[vertex][i] == 1) {
                neighbors.add(i);
            }
        }
        return neighbors;
    }

    // Get in-neighbors (predecessors)
    public ArrayList<Integer> getInNeighbors(int vertex) {
        ArrayList<Integer> neighbors = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            if (adjMatrix[i][vertex] == 1) {
                neighbors.add(i);
            }
        }
        return neighbors;
    }

    // BFS traversal starting from given vertex
    public void bfs(int startVertex) {
        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new LinkedList<>();
        
        visited[startVertex] = true;
        queue.add(startVertex);
        
        System.out.println("BFS Traversal:");
        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");
            
            for (int neighbor : getOutNeighbors(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }
}
