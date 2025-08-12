package com.project.graph1;

import java.util.ArrayList;
import java.util.PriorityQueue;


public class MinimunSpiningTree_PrismAlgo {

	public static void main(String[] args) {
		int V = 6;
		ArrayList<Edge>[] graph = new ArrayList[V];
		createGraph(graph);
		
		prismAlgo(graph, V);
	}
	
	public static void prismAlgo(ArrayList<Edge>[] graph, int V) {
		//ELog(E)
		PriorityQueue<Pair> minHeap = new PriorityQueue<>();// non-mst set
		boolean[] visited = new boolean[V];// mst set
		
		minHeap.offer(new Pair(0, 0));
		
		int mstCost = 0;
		
		while(!minHeap.isEmpty()) {
			Pair curr = minHeap.poll();
			if(!visited[curr.node]) {
				visited[curr.node] = true;
				mstCost += curr.cost;
				
				for(int i = 0; i < graph[curr.node].size(); i++) {
					Edge e = graph[curr.node].get(i);
					if(!visited[e.dest]) {
						minHeap.offer(new Pair(e.dest, e.wt));
					}
				}
			}
		}
		
		System.out.println("mstCost :: " + mstCost);
	}

	public static void createGraph(ArrayList<Edge>[] graph) {
		for(int i = 0; i < graph.length; i++) {
			graph[i] = new ArrayList<Edge>();
		}
		
		graph[0].add(new Edge(0, 1, 10));
		graph[0].add(new Edge(0, 2, 15));
		graph[0].add(new Edge(0, 3, 30));
		
		graph[1].add(new Edge(1, 0, 10));
		graph[1].add(new Edge(1, 3, 40));
		
		graph[2].add(new Edge(2, 0, 15));
		graph[2].add(new Edge(2, 3, 50));
		
		graph[3].add(new Edge(3, 1, 40));
		graph[3].add(new Edge(3, 2, 50));
		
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
		private int cost;
		
		public Pair(int node, int cost) {
			this.node = node;
			this.cost = cost;
		}

		@Override
		public int compareTo(Pair p) {
			return this.cost - p.cost;// ascending
		}
	}
}
