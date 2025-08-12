package com.project.graph;

import java.util.ArrayList;

public class DirectedWeightedGraph {
	private int vertices;
	private int[][] adjMatrix;
	private static final int INF = Integer.MAX_VALUE;

	public DirectedWeightedGraph(int vertices) {
		this.vertices = vertices;
		this.adjMatrix = new int[vertices][vertices];

		// Initialize with INF (no edge) except diagonal (distance to self is 0)
		for (int i = 0; i < vertices; i++) {
			for (int j = 0; j < vertices; j++) {
				adjMatrix[i][j] = (i == j) ? 0 : INF;
			}
		}
	}

	// Add weighted directed edge
	public void addEdge(int source, int destination, int weight) {
		adjMatrix[source][destination] = weight;
	}

	// Remove edge
	public void removeEdge(int source, int destination) {
		adjMatrix[source][destination] = INF;
	}

	// Check if edge exists
	public boolean hasEdge(int source, int destination) {
		return adjMatrix[source][destination] != INF;
	}

	// Get edge weight
	public int getEdgeWeight(int source, int destination) {
		return adjMatrix[source][destination];
	}

	// Print adjacency matrix with weights
	public void printMatrix() {
		System.out.println("Weighted Adjacency Matrix:");
		for (int i = 0; i < vertices; i++) {
			for (int j = 0; j < vertices; j++) {
				String value = adjMatrix[i][j] == INF ? "∞" : String.valueOf(adjMatrix[i][j]);
				System.out.printf("%-4s", value);
			}
			System.out.println();
		}
	}

	// Get out-neighbors with weights
	public ArrayList<int[]> getOutNeighborsWithWeights(int vertex) {
		ArrayList<int[]> neighbors = new ArrayList<>();
		for (int i = 0; i < vertices; i++) {
			if (adjMatrix[vertex][i] != INF && vertex != i) {
				neighbors.add(new int[] { i, adjMatrix[vertex][i] });
			}
		}
		return neighbors;
	}

	// Get in-neighbors with weights
	public ArrayList<int[]> getInNeighborsWithWeights(int vertex) {
		ArrayList<int[]> neighbors = new ArrayList<>();
		for (int i = 0; i < vertices; i++) {
			if (adjMatrix[i][vertex] != INF && i != vertex) {
				neighbors.add(new int[] { i, adjMatrix[i][vertex] });
			}
		}
		return neighbors;
	}
}