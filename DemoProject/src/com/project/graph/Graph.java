package com.project.graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Graph {
	private int vertices;
	private int[][] adjMatrix;
	private boolean isDirected;

	// Constructor
	public Graph(int vertices, boolean isDirected) {
		this.vertices = vertices;
		this.isDirected = isDirected;
		this.adjMatrix = new int[vertices][vertices];
	}

	// Add edge (unweighted)
	public void addEdge(int source, int destination) {
		adjMatrix[source][destination] = 1;
		if (!isDirected) {
			adjMatrix[destination][source] = 1; // For undirected graph
		}
	}

	// Add weighted edge
	public void addEdge(int source, int destination, int weight) {
		adjMatrix[source][destination] = weight;
		if (!isDirected) {
			adjMatrix[destination][source] = weight;
		}
	}

	// Remove edge
	public void removeEdge(int source, int destination) {
		adjMatrix[source][destination] = 0;
		if (!isDirected) {
			adjMatrix[destination][source] = 0;
		}
	}

	// Check if edge exists
	public boolean hasEdge(int source, int destination) {
		return adjMatrix[source][destination] != 0;
	}

	// Get edge weight
	public int getEdgeWeight(int source, int destination) {
		return adjMatrix[source][destination];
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

	// BFS traversal
	public void bfs(int startVertex) {
		boolean[] visited = new boolean[vertices];
		Queue<Integer> queue = new LinkedList<>();

		visited[startVertex] = true;
		queue.add(startVertex);

		System.out.println("BFS Traversal:");
		while (!queue.isEmpty()) {
			int current = queue.poll();
			System.out.print(current + " ");

			for (int i = 0; i < vertices; i++) {
				if (adjMatrix[current][i] != 0 && !visited[i]) {
					visited[i] = true;
					queue.add(i);
				}
			}
		}
		System.out.println();
	}

	// DFS traversal (iterative)
	public void dfs(int startVertex) {
		boolean[] visited = new boolean[vertices];
		Stack<Integer> stack = new Stack<>();

		stack.push(startVertex);

		System.out.println("DFS Traversal:");
		while (!stack.isEmpty()) {
			int current = stack.pop();

			if (!visited[current]) {
				System.out.print(current + " ");
				visited[current] = true;
			}

			for (int i = vertices - 1; i >= 0; i--) {
				if (adjMatrix[current][i] != 0 && !visited[i]) {
					stack.push(i);
				}
			}
		}
		System.out.println();
	} // Get all neighbors of a vertex

	public ArrayList<Integer> getNeighbors(int vertex) {
		ArrayList<Integer> neighbors = new ArrayList<>();
		for (int i = 0; i < vertices; i++) {
			if (adjMatrix[vertex][i] != 0) {
				neighbors.add(i);
			}
		}
		return neighbors;
	}

	// Calculate in-degree and out-degree (for directed graphs)
	public void calculateDegrees() {
		if (!isDirected) {
			System.out.println("Degrees are same for all vertices in undirected graph");
			return;
		}

		System.out.println("Vertex\tIn-Degree\tOut-Degree");
		for (int i = 0; i < vertices; i++) {
			int inDegree = 0;
			int outDegree = 0;

			for (int j = 0; j < vertices; j++) {
				if (adjMatrix[j][i] != 0)
					inDegree++;
				if (adjMatrix[i][j] != 0)
					outDegree++;
			}

			System.out.println(i + "\t" + inDegree + "\t\t" + outDegree);
		}
	}

}
