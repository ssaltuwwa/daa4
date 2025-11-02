import graph.scc.SCCFinder;
import graph.scc.SCCResult;
import graph.topo.TopologicalSorter;
import graph.topo.TopoResult;
import graph.dagsp.DAGShortestPath;
import graph.dagsp.ShortestPathResult;
import graph.dagsp.CriticalPathResult;
import graph.model.Graph;
import graph.model.Edge;
import utils.GraphGenerator;
import utils.JsonParser;

import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) {
        try {
            System.out.println("=== Smart City Scheduling Analysis ===\n");

            // Create data directory if it doesn't exist
            new File("data").mkdirs();

            // Test with the provided tasks.json structure first
            testWithProvidedData();

            // Then test with generated datasets
            testWithGeneratedDatasets();

        } catch (Exception e) {
            System.err.println("Error in main: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void testWithProvidedData() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ANALYSIS WITH PROVIDED TASKS.JSON STRUCTURE");
        System.out.println("=".repeat(60));

        // Create graph from the provided data in tasks.json
        List<Edge> edges = Arrays.asList(
                new Edge(0, 1, 3),
                new Edge(1, 2, 2),
                new Edge(2, 3, 4),
                new Edge(3, 1, 1),  // Creates cycle 1-2-3-1
                new Edge(4, 5, 2),
                new Edge(5, 6, 5),
                new Edge(6, 7, 1)
        );

        Graph graph = new Graph(8, edges, "edge");
        graph.printGraph();

        analyzeGraph(graph, 4); // source = 4 as per tasks.json
    }

    private static void testWithGeneratedDatasets() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("GENERATING TEST DATASETS");
        System.out.println("=".repeat(60));

        // Generate datasets first - ТЕПЕРЬ ПРАВИЛЬНЫЙ ВЫЗОВ
        GraphGenerator.generateDatasets();

        // Только основные датасеты для теста
        String[] datasets = {
                "small_dag", "small_cyclic", "small_mixed",
                "medium_multiscc", "medium_dense"
        };

        for (String dataset : datasets) {
            try {
                System.out.println("\n" + "=".repeat(50));
                System.out.println("ANALYSIS WITH DATASET: " + dataset.toUpperCase());
                System.out.println("=".repeat(50));

                Graph graph = JsonParser.loadGraphFromFile("data/" + dataset + ".json");
                if (graph != null) {
                    graph.printGraph();
                    analyzeGraph(graph, 0);
                } else {
                    System.out.println("Failed to load dataset: " + dataset);
                }
            } catch (Exception e) {
                System.out.println("Error analyzing dataset " + dataset + ": " + e.getMessage());
            }
        }
    }

    private static void analyzeGraph(Graph originalGraph, int source) {
        try {
            // 1. Find Strongly Connected Components
            System.out.println("\n1. STRONGLY CONNECTED COMPONENTS ANALYSIS");
            SCCFinder sccFinder = new SCCFinder(originalGraph);
            SCCResult sccResult = sccFinder.findSCCs();
            sccResult.printResults();

            // Build condensation graph
            System.out.println("\nBuilding condensation graph...");
            Graph condensationGraph = sccFinder.buildCondensationGraph();
            System.out.println("Condensation Graph:");
            condensationGraph.printGraph();

            // Map original source to condensation graph source
            int condensedSource = sccFinder.mapNodeToComponent(source);
            System.out.println("Original source node " + source + " maps to component " + condensedSource + " in condensation graph");

            // 2. Topological Sort on Condensation Graph
            System.out.println("\n2. TOPOLOGICAL SORT ANALYSIS");
            System.out.println("Using Kahn's algorithm:");
            TopoResult kahnResult = TopologicalSorter.topologicalSortKahn(condensationGraph);
            kahnResult.printResults("Kahn's");

            System.out.println("\nUsing DFS algorithm:");
            TopoResult dfsResult = TopologicalSorter.topologicalSortDFS(condensationGraph);
            dfsResult.printResults("DFS");

            // 3. Shortest Paths in DAG
            System.out.println("\n3. SHORTEST PATHS ANALYSIS");
            DAGShortestPath dagSP = new DAGShortestPath(condensationGraph);
            ShortestPathResult spResult = dagSP.findShortestPaths(condensedSource);
            spResult.printResults();

            // 4. Critical Path (Longest Path)
            System.out.println("\n4. CRITICAL PATH ANALYSIS");
            CriticalPathResult criticalPath = dagSP.findCriticalPath(condensedSource);
            criticalPath.printResults();

        } catch (Exception e) {
            System.out.println("Error during graph analysis: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Simple test method for basic functionality
    public static void quickTest() {
        System.out.println("=== QUICK TEST ===");

        // Simple test graph
        List<Edge> edges = Arrays.asList(
                new Edge(0, 1, 2),
                new Edge(1, 2, 3),
                new Edge(2, 3, 1)
        );

        Graph graph = new Graph(4, edges, "edge");
        graph.printGraph();

        // Test SCC
        SCCFinder sccFinder = new SCCFinder(graph);
        SCCResult result = sccFinder.findSCCs();
        result.printResults();

        System.out.println("Quick test completed!");
    }
}