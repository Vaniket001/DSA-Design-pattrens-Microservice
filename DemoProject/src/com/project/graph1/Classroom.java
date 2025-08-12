package com.project.graph1;

import java.util.ArrayList;

public class Classroom {

	public static void main(String[] args) {
		int v = 4;
		
		ArrayList<Edge>[] graph = new ArrayList[v];
		createGraph(graph);
		
		getNeighbours(graph);
		
		
	}
	
	public static void createGraph(ArrayList<Edge>[] graph) {
		for(int i = 0; i < graph.length; i++) {
			graph[i] = new ArrayList<>();
		}
		
		graph[0].add(new Edge(0, 1, 2));
		
		graph[1].add(new Edge(1, 2, 10));
		graph[1].add(new Edge(1, 3, 0));
		
        graph[2].add(new Edge(2, 0, 2));
		graph[2].add(new Edge(2, 1, 10));
		graph[2].add(new Edge(2, 3, -1));
		
		graph[3].add(new Edge(3, 1, 0));
		graph[3].add(new Edge(3, 2, -1));
	}
	
	public static void getNeighbours(ArrayList<Edge>[] graph) {
		for(ArrayList<Edge> list : graph) {
			Edge e1 = (Edge) list.get(0);
			System.out.print(e1.src + " -> ");
			for(int i = 0; i < list.size(); i++) {
				Edge e = (Edge) list.get(i);
				System.out.print("{" + e.dest + "," + e.wt + "} ");
			}
			System.out.println();
		}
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
}
