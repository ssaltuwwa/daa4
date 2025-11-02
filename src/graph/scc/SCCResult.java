package graph.scc;

import graph.model.Metrics;

import java.util.*;

public class SCCResult {
    public final List<List<Integer>> components;
    public final int[] compId;
    public final Metrics metrics;

    public SCCResult(List<List<Integer>> components, int[] compId, Metrics metrics) {
        this.components = components;
        this.compId = compId;
        this.metrics = metrics;
    }

    public void printResults() {
        System.out.println("Strongly Connected Components:");
        System.out.println("Number of SCCs: " + components.size());
        for (int i = 0; i < components.size(); i++) {
            System.out.println("  SCC " + i + ": " + components.get(i) +
                    " (size: " + components.get(i).size() + ")");
        }
        metrics.printMetrics("SCC Detection");
    }
}