package graph.scc;

import graph.model.Graph;
import graph.model.Metrics;
import graph.model.Edge;

import java.util.*;

public class SCCFinder {
    private final Graph graph;
    private boolean[] visited;
    private Stack<Integer> stack;
    private List<List<Integer>> components;
    private int[] compId;

    public SCCFinder(Graph graph) {
        this.graph = graph;
    }

    public SCCResult findSCCs() {
        Metrics metrics = new Metrics();
        metrics.startTimer();

        components = new ArrayList<>();
        visited = new boolean[graph.getN()];
        stack = new Stack<>();
        compId = new int[graph.getN()];

        // First DFS pass
        for (int i = 0; i < graph.getN(); i++) {
            if (!visited[i]) {
                dfsFirst(i, metrics);
            }
        }

        // Second DFS pass on reversed graph
        Arrays.fill(visited, false);
        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (!visited[node]) {
                List<Integer> component = new ArrayList<>();
                dfsSecond(node, component, metrics);
                components.add(component);

                // Assign component ID to all nodes in this SCC
                for (int nodeInComp : component) {
                    compId[nodeInComp] = components.size() - 1;
                }
            }
        }

        metrics.stopTimer();
        return new SCCResult(components, compId, metrics);
    }

    private void dfsFirst(int u, Metrics metrics) {
        metrics.incrementDfsVisits();
        visited[u] = true;
        for (int v : graph.getAdj(u)) {
            metrics.incrementEdgeTraversals();
            if (!visited[v]) {
                dfsFirst(v, metrics);
            }
        }
        stack.push(u);
    }

    private void dfsSecond(int u, List<Integer> component, Metrics metrics) {
        metrics.incrementDfsVisits();
        visited[u] = true;
        component.add(u);
        for (int v : graph.getAdjReverse(u)) {
            metrics.incrementEdgeTraversals();
            if (!visited[v]) {
                dfsSecond(v, component, metrics);
            }
        }
    }

    public Graph buildCondensationGraph() {
        SCCResult result = findSCCs();
        List<List<Integer>> sccs = result.components;
        int[] compId = result.compId;

        // Build edges between components
        Set<String> compEdges = new HashSet<>();
        List<Edge> condensationEdges = new ArrayList<>();

        for (Edge edge : graph.getEdges()) {
            int uComp = compId[edge.u];
            int vComp = compId[edge.v];
            if (uComp != vComp) {
                String edgeKey = uComp + "-" + vComp;
                if (!compEdges.contains(edgeKey)) {
                    condensationEdges.add(new Edge(uComp, vComp, edge.w));
                    compEdges.add(edgeKey);
                }
            }
        }

        return new Graph(sccs.size(), condensationEdges, "edge");
    }

    public int mapNodeToComponent(int node) {
        return compId[node];
    }
}