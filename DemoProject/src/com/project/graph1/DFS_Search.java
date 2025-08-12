package com.project.graph1;

import java.util.ArrayList;

public class DFS_Search {

	public static void main(String[] args) {
		int v = 7;
		ArrayList<Edge>[] graph = new ArrayList[v];
		createGraph(graph);
		
		getNeighbours(graph);
		
		boolean[] visited = new boolean[v];
		for(int i = 0; i < v; i++) {
			if(!visited[i]) {
				dfs(graph, i, visited);				
			}
		}
		System.out.println();
		printAllPaths(graph, 0, new boolean[v], "0", 5);
	}
	
	public static void dfs(ArrayList<Edge>[] graph, int current, boolean[] visited) {
		
		if(!visited[current]) {
			System.out.print(current + " ");
			visited[current] = true;
			
			for(int i = 0; i < graph[current].size(); i++) {
				Edge e  = graph[current].get(i);
				dfs(graph, e.dest, visited);
			}
		}
	}
	
//	public static void dfs1(ArrayList<Edge>[] graph, int current, boolean[] visited) {
//		
//			System.out.print(current + " ");
//			visited[current] = true;
//			
//			for(int i = 0; i < graph[current].size(); i++) {
//				Edge e  = graph[current].get(i);
//				if(!visited[current])
//				dfs1(graph, e.dest, visited);
//			}
//	}
	
	public static void printAllPaths(ArrayList<Edge>[] graph, int curr, boolean[] visited, String path, int target) {
		if(curr == target) {
			System.out.println(path);
			return;
		}
		
		for(int i = 0; i < graph[curr].size(); i++) {
			Edge e = graph[curr].get(i);
			if(!visited[e.dest]) {
				visited[curr] = true;
				printAllPaths(graph, e.dest, visited, path + e.dest, target);
				visited[curr] = false;
			}
		}
	}

	public static void createGraph(ArrayList<Edge>[] graph) {
		for(int i = 0; i < graph.length; i++) {
			graph[i] = new ArrayList<Edge>();
		}
		
		graph[0].add(new Edge(0, 1));
		graph[0].add(new Edge(0, 2));
		
		graph[1].add(new Edge(1, 0));
		graph[1].add(new Edge(1, 3));
		
		graph[2].add(new Edge(2, 0));
		graph[2].add(new Edge(2, 4));
		
		graph[3].add(new Edge(3, 1));
		graph[3].add(new Edge(3, 4));
		graph[3].add(new Edge(3, 5));
		
		graph[4].add(new Edge(4, 2));
		graph[4].add(new Edge(4, 3));
		graph[4].add(new Edge(4, 5));
		
		graph[5].add(new Edge(5, 3));
		graph[5].add(new Edge(5, 4));
		graph[5].add(new Edge(5, 6));
		
		graph[6].add(new Edge(6, 5));
	}
	
	public static void getNeighbours(ArrayList<Edge>[] graph) {
		for(ArrayList<Edge> list : graph) {
			Edge e1 = (Edge) list.get(0);
			System.out.print(e1.src + " -> ");
			for(int i = 0; i < list.size(); i++) {
				Edge e = (Edge) list.get(i);
				System.out.print(e.dest + " ");
			}
			System.out.println();
		}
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
