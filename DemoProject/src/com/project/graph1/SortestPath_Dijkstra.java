package com.project.graph1;

import java.util.ArrayList;
import java.util.PriorityQueue;

public class SortestPath_Dijkstra {

	public static void main(String[] args) {
		
		int V = 6;
		ArrayList<Edge>[] graph = new ArrayList[V];
		createGraph(graph);
		
		dijkstra(graph, 0, V);
		
	}
	// O(E + E log(V))
	public static void dijkstra(ArrayList<Edge>[] graph, int src, int V) {
		PriorityQueue<Pair> minHeap = new PriorityQueue<>();
		int[] dist = new int[V];
		for(int i = 0; i < V; i++) {
			if(i != src) {
				dist[i] = Integer.MAX_VALUE;
			}
		}
		boolean[] visited = new boolean[V];
		
		minHeap.offer(new Pair(src, 0));
		
		while(!minHeap.isEmpty()) {
			Pair curr = minHeap.poll();// Shortest
			if(!visited[curr.node]) {
				visited[curr.node] = true;
				
				for(int i = 0; i < graph[curr.node].size(); i++) {
					Edge e = graph[curr.node].get(i);
					int u = e.src;
					int v = e.dest;
					if(dist[u] + e.wt < dist[v]) {
						dist[v] = dist[u] + e.wt;
						minHeap.offer(new Pair(v, dist[v]));
					}
				}
			}
		}
		
		for(int shortestDis : dist) {
			System.out.print(shortestDis + " ");
		}
		System.out.println();
	}
	
	public static void createGraph(ArrayList<Edge>[] graph) {
		for(int i = 0; i < graph.length; i++) {
			graph[i] = new ArrayList<Edge>();
		}
		
		graph[0].add(new Edge(0, 1, 2));
		graph[0].add(new Edge(0, 2, 4));
		
		graph[1].add(new Edge(1, 3, 7));
		graph[1].add(new Edge(1, 2, 1));
		
		graph[2].add(new Edge(2, 4, 3));
		
		graph[3].add(new Edge(3, 5, 1));
		
		graph[4].add(new Edge(4, 3, 2));
		graph[4].add(new Edge(4, 5, 5));
		
	}

	
	public static class Edge{
		private int src;
		private int dest;
		private int wt;
		
		public Edge(int src, int dest, int wt) {
			this.src = src;
			this.dest = dest;
			this.wt = wt;
		}
	}
	
	public static class Pair implements Comparable<Pair>{
		private int node;
		private int dist;
		
		public Pair(int node, int dist) {
			this.node = node;
			this.dist = dist;
		}

		@Override
		public int compareTo(Pair p) {
			return this.dist - p.dist;// ascending
		}
	}
}
