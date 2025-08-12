package com.project.graph1;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Coloring_BipartiteGrapth_BFS {

	public static void main(String[] args) {
        int v = 4; // Reduced size for simplicity
        ArrayList<Edge>[] graph = new ArrayList[v];
        createGraph(graph);
        
        System.out.println("Is the graph bipartite :: " + isBipartite(graph));
	}
	
    public static boolean isBipartite(ArrayList<Edge>[] graph) {
        int v = graph.length;
        int[] color = new int[v]; // 0=uncolored, 1=red, -1=blue

        for (int i = 0; i < v; i++) {
            if (color[i] == 0) {
                if (!isBipartiteBFS(graph, i, color)) {
                    return false;
                }
            }
        }
        return true;
    }
	
    private static boolean isBipartiteBFS(ArrayList<Edge>[] graph, int start, int[] color) {
        Queue<Integer> queue = new LinkedList<>();
        color[start] = 1; // Start with red
        queue.offer(start);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            for (Edge e : graph[node]) {
                int neighbor = e.dest;
                if (color[neighbor] == color[node]) {
                    return false; // Same color - conflict
                }
                if (color[neighbor] == 0) {
                    color[neighbor] = -color[node]; // Alternate color
                    queue.offer(neighbor);
                }
            }
        }
        return true;
    }
	
    public static void createGraph(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }
        
        // Simple bipartite graph
        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 3));
        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 2));
        graph[2].add(new Edge(2, 1));
        graph[2].add(new Edge(2, 3));
        graph[3].add(new Edge(3, 0));
        graph[3].add(new Edge(3, 2));
        
        // Add this edge to make it non-bipartite (creates triangle 0-1-2-0)
//        graph[0].add(new Edge(0, 2));
//        graph[2].add(new Edge(2, 0));
    }

    public static class Edge {
        private int src;
        private int dest;
        
        public Edge(int src, int dest) {
            this.src = src;
            this.dest = dest;
        }
    }
}
