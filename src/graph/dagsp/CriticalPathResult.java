package graph.dagsp;

import graph.model.Metrics;

import java.util.*;

public class CriticalPathResult {
    public final int[] longestDistances;
    public final int[] parent;
    public final int source;
    public final Metrics metrics;

    public CriticalPathResult(int[] longestDistances, int[] parent, int source, Metrics metrics) {
        this.longestDistances = longestDistances;
        this.parent = parent;
        this.source = source;
        this.metrics = metrics;
    }

    public int getCriticalPathLength() {
        return Arrays.stream(longestDistances).max().orElse(0);
    }

    public List<Integer> reconstructCriticalPath() {
        int maxDist = getCriticalPathLength();
        int target = -1;
        for (int i = 0; i < longestDistances.length; i++) {
            if (longestDistances[i] == maxDist) {
                target = i;
                break;
            }
        }

        if (target == -1 || target == source) {
            return Arrays.asList(source);
        }

        List<Integer> path = new ArrayList<>();
        for (int u = target; u != -1; u = parent[u]) {
            path.add(u);
        }
        Collections.reverse(path);
        return path;
    }

    public void printResults() {
        System.out.println("Critical Path Analysis:");
        System.out.println("Critical path length: " + getCriticalPathLength());

        List<Integer> criticalPath = reconstructCriticalPath();
        System.out.println("Critical path: " + criticalPath);

        System.out.println("Longest distances from source " + source + ":");
        for (int i = 0; i < longestDistances.length; i++) {
            System.out.println("  Node " + i + ": " + longestDistances[i]);
        }
        metrics.printMetrics("Critical Path");
    }
}