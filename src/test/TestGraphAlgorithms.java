package test;

import graph.model.Graph;
import graph.model.Edge;
import graph.scc.SCCFinder;
import graph.scc.SCCResult;
import graph.topo.TopologicalSorter;
import graph.topo.TopoResult;
import graph.dagsp.DAGShortestPath;
import graph.dagsp.ShortestPathResult;

import java.util.Arrays;
import java.util.List;

public class TestGraphAlgorithms {

    public static void main(String[] args) {
        System.out.println("=== Running Graph Algorithm Tests ===\n");

        int passed = 0;
        int total = 0;

        // Test 1: Graph Creation
        total++;
        if (testGraphCreation()) {
            passed++;
            System.out.println("Test 1 - Graph Creation: PASSED");
        } else {
            System.out.println("Test 1 - Graph Creation: FAILED");
        }

        // Test 2: SCC on DAG
        total++;
        if (testSCCOnDAG()) {
            passed++;
            System.out.println("Test 2 - SCC on DAG: PASSED");
        } else {
            System.out.println("Test 2 - SCC on DAG: FAILED");
        }

        // Test 3: SCC on Cyclic Graph
        total++;
        if (testSCCOnCyclic()) {
            passed++;
            System.out.println("Test 3 - SCC on Cyclic: PASSED");
        } else {
            System.out.println("Test 3 - SCC on Cyclic: FAILED");
        }

        // Test 4: Topological Sort
        total++;
        if (testTopologicalSort()) {
            passed++;
            System.out.println("Test 4 - Topological Sort: PASSED");
        } else {
            System.out.println("Test 4 - Topological Sort: FAILED");
        }

        // Test 5: Shortest Path
        total++;
        if (testShortestPath()) {
            passed++;
            System.out.println("Test 5 - Shortest Path: PASSED");
        } else {
            System.out.println("Test 5 - Shortest Path: FAILED");
        }

        // Test 6: Metrics Collection
        total++;
        if (testMetrics()) {
            passed++;
            System.out.println("Test 6 - Metrics: PASSED");
        } else {
            System.out.println("Test 6 - Metrics: FAILED");
        }

        System.out.println("\n=== Test Results: " + passed + "/" + total + " PASSED ===");
    }

    private static boolean testGraphCreation() {
        try {
            List<Edge> edges = Arrays.asList(
                    new Edge(0, 1, 2),
                    new Edge(1, 2, 3)
            );
            Graph graph = new Graph(3, edges, "edge");
            return graph.getN() == 3 && graph.getEdges().size() == 2;
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean testSCCOnDAG() {
        try {
            List<Edge> edges = Arrays.asList(
                    new Edge(0, 1, 1),
                    new Edge(1, 2, 1)
            );
            Graph graph = new Graph(3, edges, "edge");
            SCCFinder finder = new SCCFinder(graph);
            SCCResult result = finder.findSCCs();
            return result.components.size() == 3; // Each node is separate SCC in DAG
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean testSCCOnCyclic() {
        try {
            List<Edge> edges = Arrays.asList(
                    new Edge(0, 1, 1),
                    new Edge(1, 2, 1),
                    new Edge(2, 0, 1)
            );
            Graph graph = new Graph(3, edges, "edge");
            SCCFinder finder = new SCCFinder(graph);
            SCCResult result = finder.findSCCs();
            return result.components.size() == 1; // One SCC for cycle
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean testTopologicalSort() {
        try {
            List<Edge> edges = Arrays.asList(
                    new Edge(0, 1, 1),
                    new Edge(1, 2, 1)
            );
            Graph graph = new Graph(3, edges, "edge");
            TopoResult result = TopologicalSorter.topologicalSortKahn(graph);
            return result.order.size() == 3 &&
                    result.order.indexOf(0) < result.order.indexOf(1) &&
                    result.order.indexOf(1) < result.order.indexOf(2);
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean testShortestPath() {
        try {
            List<Edge> edges = Arrays.asList(
                    new Edge(0, 1, 2),
                    new Edge(1, 2, 3)
            );
            Graph graph = new Graph(3, edges, "edge");
            DAGShortestPath dagSP = new DAGShortestPath(graph);
            ShortestPathResult result = dagSP.findShortestPaths(0);
            return result.distances[0] == 0 &&
                    result.distances[1] == 2 &&
                    result.distances[2] == 5;
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean testMetrics() {
        try {
            graph.model.Metrics metrics = new graph.model.Metrics();
            metrics.startTimer();
            metrics.incrementDfsVisits();
            metrics.incrementEdgeTraversals();
            metrics.stopTimer();

            return metrics.getDfsVisits() == 1 &&
                    metrics.getEdgeTraversals() == 1 &&
                    metrics.getElapsedTime() > 0;
        } catch (Exception e) {
            return false;
        }
    }
}