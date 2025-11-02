package graph.model;

import java.util.*;

public class Graph {
    private final int n;
    private final List<Edge> edges;
    private final List<List<Integer>> adj;
    private final List<List<Integer>> adjReverse;
    private final Map<String, Integer> weights;

    public Graph(int n, List<Edge> edges, String weightModel) {
        this.n = n;
        this.edges = edges;
        this.adj = new ArrayList<>();
        this.adjReverse = new ArrayList<>();
        this.weights = new HashMap<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
            adjReverse.add(new ArrayList<>());
        }

        for (Edge edge : edges) {
            adj.get(edge.u).add(edge.v);
            adjReverse.get(edge.v).add(edge.u);
            weights.put(edge.u + "-" + edge.v, edge.w);
        }
    }

    public int getN() { return n; }
    public List<Edge> getEdges() { return edges; }
    public List<Integer> getAdj(int u) { return adj.get(u); }
    public List<Integer> getAdjReverse(int u) { return adjReverse.get(u); }
    public int getWeight(int u, int v) {
        return weights.getOrDefault(u + "-" + v, 0);
    }

    public void printGraph() {
        System.out.println("Graph with " + n + " nodes and " + edges.size() + " edges:");
        for (Edge edge : edges) {
            System.out.println("  " + edge.u + " -> " + edge.v + " (weight: " + edge.w + ")");
        }
    }
}