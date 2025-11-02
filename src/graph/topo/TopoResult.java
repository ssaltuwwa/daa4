package graph.topo;

import graph.model.Metrics;

import java.util.*;

public class TopoResult {
    public final List<Integer> order;
    public final Metrics metrics;

    public TopoResult(List<Integer> order, Metrics metrics) {
        this.order = order;
        this.metrics = metrics;
    }

    public void printResults(String algorithmName) {
        System.out.println(algorithmName + " Topological Order: " + order);
        metrics.printMetrics(algorithmName + " Topological Sort");
    }
}