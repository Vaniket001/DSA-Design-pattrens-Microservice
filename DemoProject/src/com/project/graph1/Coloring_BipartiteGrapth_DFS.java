package com.project.graph1;

import java.util.ArrayList;

public class Coloring_BipartiteGrapth_DFS {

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
                if (!bipartiteDFS(graph, i, 1, color)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    private static boolean bipartiteDFS(ArrayList<Edge>[] graph, int node, int currentColor, int[] color) {
        color[node] = currentColor;
        
        for (Edge e : graph[node]) {
            int neighbor = e.dest;
            if (color[neighbor] == currentColor) {
                return false;
            }
            if (color[neighbor] == 0 && !bipartiteDFS(graph, neighbor, -currentColor, color)) {
                return false;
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