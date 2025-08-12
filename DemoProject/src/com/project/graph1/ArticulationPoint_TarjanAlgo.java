package com.project.graph1;

import java.util.ArrayList;

public class ArticulationPoint_TarjanAlgo {

	public static void main(String[] args) {
		
//		int V = 6;
		int V = 5;
		ArrayList<Edge>[] graph = new ArrayList[V];
		createGraph(graph);
		
		getArticulationPoint(graph, V);

	}
	
	// O(V + E)
	public static void getArticulationPoint(ArrayList<Edge>[] graph, int V) {
		int[] discoverTime = new int[V];
		int[] lowDiscoverTime = new int[V];
		boolean[] visited = new boolean[V];
		boolean[] ap = new boolean[V];
		int time = 0;
		
		
		for(int i = 0; i < V; i++) {
			if(!visited[i]) {
				dfs(graph, i, visited, ap, discoverTime, lowDiscoverTime, time, -1);
			}
		}
		
		for(int i = 0; i < V; i++) {
			if(ap[i]) {
				System.out.println("AP : " + i);
			}
		}
	}
	
	public static void dfs(ArrayList<Edge>[] graph, int curr, boolean[] visited, boolean[] ap, int[] dt, int[] low, int time, int parent) {
		visited[curr] = true;
		dt[curr] = low[curr] = ++time;
		int children = 0;
		for(int i = 0; i < graph[curr].size(); i++) {
			Edge e = graph[curr].get(i);
			int neigh = e.dest;
			
			if(parent == neigh) {
				continue;
			}else if(visited[neigh]) {
				low[curr] = Math.min(low[curr], dt[neigh]);
			}else {
				dfs(graph, neigh, visited, ap, dt, low, time, curr);
				low[curr] = Math.min(low[curr], low[neigh]);
				if(dt[curr] <= low[neigh] && parent != -1) {
					ap[curr] = true;
				}
				children++;
			}
		}
		if(parent == -1 && children > 1) {
			ap[curr] = true;
		}
	}
	
	public static void createGraph(ArrayList<Edge>[] graph) {
		for(int i = 0; i < graph.length; i++) {
			graph[i] = new ArrayList<Edge>();
		}
		
		graph[0].add(new Edge(0, 1));
		graph[0].add(new Edge(0, 2));
		graph[0].add(new Edge(0, 3));
		
		graph[1].add(new Edge(1, 0));
		graph[1].add(new Edge(1, 2));
		
		graph[2].add(new Edge(2, 0));
		graph[2].add(new Edge(2, 1));
		
		graph[3].add(new Edge(3, 0));
		graph[3].add(new Edge(3, 4));
		//graph[3].add(new Edge(3, 5));
		
		graph[4].add(new Edge(4, 3));
		//graph[4].add(new Edge(4, 5));
		
		//graph[5].add(new Edge(5, 3));
		//graph[5].add(new Edge(5, 4));
		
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
