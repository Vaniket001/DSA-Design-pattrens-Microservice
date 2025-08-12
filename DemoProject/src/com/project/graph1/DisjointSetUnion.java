package com.project.graph1;

public class DisjointSetUnion {
    private int[] parent;
    private int[] rank;

    // Initialize DSU with 'n' elements
    public DisjointSetUnion(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i; // Each element is its own parent initially
            rank[i] = 0;   // Initial rank is 0
        }
    }
    
    // Example usage (similar to LeetCode's driver code)
    public static void main(String[] args) {
        // Input: Number of elements and union operations
        int n = 5; // 5 elements (0 to 4)
        int[][] unions = {{0, 1}, {2, 3}, {3, 4}}; // Union operations

        DisjointSetUnion dsu = new DisjointSetUnion(n);

        // Perform unions
        for (int[] pair : unions) {
            dsu.union(pair[0], pair[1]);
        }

        // Check connections (queries)
        int[][] queries = {{0, 1}, {1, 2}, {3, 4}};
        for (int[] query : queries) {
            boolean connected = dsu.isConnected(query[0], query[1]);
            System.out.println(
                "Are " + query[0] + " and " + query[1] + " connected? " + connected
            );
        }

        // Expected Output:
        // Are 0 and 1 connected? true
        // Are 1 and 2 connected? false
        // Are 3 and 4 connected? true
    }

    // Find the root of 'x' with path compression
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // Path compression
        }
        return parent[x];
    }

    // Union the sets containing 'x' and 'y'
    public void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX == rootY) return; // Already in the same set

        // Union by rank: attach smaller tree to larger tree
        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } else {
            parent[rootY] = rootX;
            rank[rootX]++; // Increase rank if ranks are equal
        }
    }

    // Check if 'x' and 'y' are in the same set
    public boolean isConnected(int x, int y) {
        return find(x) == find(y);
    }


}
