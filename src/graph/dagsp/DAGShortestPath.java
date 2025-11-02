package graph.dagsp;

import graph.model.Graph;
import graph.model.Metrics;
import graph.model.Edge;
import graph.topo.TopologicalSorter;
import graph.topo.TopoResult;

import java.util.*;

public class DAGShortestPath {
    private final Graph graph;

    public DAGShortestPath(Graph graph) {
        this.graph = graph;
    }

    public ShortestPathResult findShortestPaths(int source) {
        Metrics metrics = new Metrics();
        metrics.startTimer();

        // Get topological order
        TopoResult topoResult = TopologicalSorter.topologicalSortDFS(graph);
        List<Integer> topoOrder = topoResult.order;

        // Initialize distances
        int n = graph.getN();
        int[] dist = new int[n];
        int[] parent = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        dist[source] = 0;

        // Relax edges in topological order
        for (int u : topoOrder) {
            if (dist[u] != Integer.MAX_VALUE) {
                for (int v : graph.getAdj(u)) {
                    metrics.incrementEdgeTraversals();
                    metrics.incrementRelaxOperations();

                    int weight = graph.getWeight(u, v);
                    if (dist[u] + weight < dist[v]) {
                        dist[v] = dist[u] + weight;
                        parent[v] = u;
                    }
                }
            }
        }

        metrics.stopTimer();
        return new ShortestPathResult(dist, parent, source, metrics);
    }

    public CriticalPathResult findCriticalPath(int source) {
        Metrics metrics = new Metrics();
        metrics.startTimer();

        // Get topological order
        TopoResult topoResult = TopologicalSorter.topologicalSortDFS(graph);
        List<Integer> topoOrder = topoResult.order;

        // Initialize distances for longest path
        int n = graph.getN();
        int[] dist = new int[n];
        int[] parent = new int[n];
        Arrays.fill(dist, Integer.MIN_VALUE);
        Arrays.fill(parent, -1);
        dist[source] = 0;

        // Relax edges in topological order for LONGEST path
        for (int u : topoOrder) {
            // Only process nodes that are reachable from source
            if (dist[u] != Integer.MIN_VALUE) {
                for (int v : graph.getAdj(u)) {
                    metrics.incrementEdgeTraversals();
                    metrics.incrementRelaxOperations();

                    int weight = graph.getWeight(u, v);
                    // For longest path, we want to MAXIMIZE the distance
                    if (dist[u] + weight > dist[v]) {
                        dist[v] = dist[u] + weight;
                        parent[v] = u;
                    }
                }
            }
        }

        metrics.stopTimer();
        return new CriticalPathResult(dist, parent, source, metrics);
    }
}