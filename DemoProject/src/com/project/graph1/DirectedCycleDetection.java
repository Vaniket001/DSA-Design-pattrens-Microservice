package com.project.graph1;

import java.util.ArrayList;

public class DirectedCycleDetection {

	public static void main(String[] args) {
		int v = 4;
		ArrayList<Edge>[] graph = new ArrayList[v];
		createGraph(graph);
		
		boolean[] visited = new boolean[v];
		boolean[] recStack = new boolean[v];
		for(int i = 0; i < v; i++) {
			if(!visited[i]) {
				boolean isCycleDirected = isCycleDirected(graph, visited, 0, recStack);
				if(isCycleDirected) {
					System.out.println("isCycleDirected :: " + isCycleDirected);
					break;
				}
			}
		}
		
	}
	
	public static boolean isCycleDirected(ArrayList<Edge>[] graph, boolean[] visited, int curr, boolean[] recursionStack) {
		visited[curr] = true;
		recursionStack[curr] = true;
		
		for(int i = 0; i < graph[curr].size(); i++) {
			Edge e = graph[curr].get(i);
			if(recursionStack[e.dest]) {// cycle exist condition
				return true;
			}else if(!visited[e.dest] && isCycleDirected(graph, visited, e.dest, recursionStack)) {
				return true;
			}
		}
		
		recursionStack[curr] = false;
		return false;
	}
	
	public static void createGraph(ArrayList<Edge>[] graph) {
		for(int i = 0; i < graph.length; i++) {
			graph[i] = new ArrayList<Edge>();
		}
		
		graph[0].add(new Edge(0, 2));

		graph[1].add(new Edge(1, 0));
		
		graph[2].add(new Edge(2, 3));
		
		graph[3].add(new Edge(3, 0));
		
	}
	
	public static class Edge{
		private int src;
		private int dest;
		
		public Edge(int src, int dest) {
			this.src = src;
			this.dest = dest;
		}
	}

}
