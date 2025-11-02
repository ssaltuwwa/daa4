package graph.topo;

import graph.model.Graph;
import graph.model.Metrics;

import java.util.*;

public class TopologicalSorter {

    public static TopoResult topologicalSortKahn(Graph graph) {
        Metrics metrics = new Metrics();
        metrics.startTimer();

        int n = graph.getN();
        int[] inDegree = new int[n];

        // Calculate in-degrees
        for (int u = 0; u < n; u++) {
            for (int v : graph.getAdj(u)) {
                inDegree[v]++;
                metrics.incrementEdgeTraversals();
            }
        }

        // Initialize queue with nodes having 0 in-degree
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
                metrics.incrementQueueOperations();
            }
        }

        List<Integer> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            int u = queue.poll();
            metrics.incrementQueueOperations();
            result.add(u);

            for (int v : graph.getAdj(u)) {
                metrics.incrementEdgeTraversals();
                inDegree[v]--;
                if (inDegree[v] == 0) {
                    queue.offer(v);
                    metrics.incrementQueueOperations();
                }
            }
        }

        metrics.stopTimer();
        return new TopoResult(result, metrics);
    }

    public static TopoResult topologicalSortDFS(Graph graph) {
        Metrics metrics = new Metrics();
        metrics.startTimer();

        int n = graph.getN();
        boolean[] visited = new boolean[n];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfsTopo(i, graph, visited, stack, metrics);
            }
        }

        List<Integer> result = new ArrayList<>();
        while (!stack.isEmpty()) {
            result.add(stack.pop());
        }

        metrics.stopTimer();
        return new TopoResult(result, metrics);
    }

    private static void dfsTopo(int u, Graph graph, boolean[] visited,
                                Stack<Integer> stack, Metrics metrics) {
        metrics.incrementDfsVisits();
        visited[u] = true;

        for (int v : graph.getAdj(u)) {
            metrics.incrementEdgeTraversals();
            if (!visited[v]) {
                dfsTopo(v, graph, visited, stack, metrics);
            }
        }

        stack.push(u);
    }
}