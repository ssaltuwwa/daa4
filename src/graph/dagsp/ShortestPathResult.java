package graph.dagsp;

import graph.model.Metrics;

import java.util.*;

public class ShortestPathResult {
    public final int[] distances;
    public final int[] parent;
    public final int source;
    public final Metrics metrics;

    public ShortestPathResult(int[] distances, int[] parent, int source, Metrics metrics) {
        this.distances = distances;
        this.parent = parent;
        this.source = source;
        this.metrics = metrics;
    }

    public List<Integer> reconstructPath(int target) {
        if (distances[target] == Integer.MAX_VALUE) {
            return Collections.emptyList();
        }

        List<Integer> path = new ArrayList<>();
        for (int u = target; u != -1; u = parent[u]) {
            path.add(u);
        }
        Collections.reverse(path);
        return path;
    }

    public void printResults() {
        System.out.println("Shortest distances from source " + source + ":");
        for (int i = 0; i < distances.length; i++) {
            String dist = distances[i] == Integer.MAX_VALUE ?
                    "INF" : String.valueOf(distances[i]);
            System.out.println("  Node " + i + ": " + dist);
        }

        // Reconstruct and print a sample path
        for (int i = 0; i < distances.length; i++) {
            if (distances[i] != Integer.MAX_VALUE && i != source) {
                List<Integer> path = reconstructPath(i);
                System.out.println("  Path to " + i + ": " + path + " (distance: " + distances[i] + ")");
                break;
            }
        }
        metrics.printMetrics("Shortest Path");
    }
}