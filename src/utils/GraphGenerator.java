package utils;

import graph.model.Graph;
import graph.model.Edge;

import java.util.*;
import java.io.*;

public class GraphGenerator {

    public static void main(String[] args) {
        generateDatasets();
        System.out.println("Generated all test datasets in data/ folder");
    }

    public static void generateDatasets() {
        Random random = new Random(42);

        generateSmallGraphs(random);
        generateMediumGraphs(random);
        generateLargeGraphs(random);
        generateSpecialGraphs(random);

        System.out.println("Total datasets generated: 12");
    }

    private static void generateSmallGraphs(Random random) {
        generateGraph("small_dag", 8, 12, false, random, 1, 5);
        generateGraph("small_cyclic", 10, 15, true, random, 1, 5);
        generateGraph("small_mixed", 9, 14, true, random, 1, 5);
        System.out.println("Generated 3 small graphs");
    }

    private static void generateMediumGraphs(Random random) {
        generateGraph("medium_multiscc", 15, 25, true, random, 1, 10);
        generateGraph("medium_dense", 18, 40, false, random, 1, 8);
        generateGraph("medium_sparse", 20, 22, true, random, 1, 7);
        System.out.println("Generated 3 medium graphs");
    }

    private static void generateLargeGraphs(Random random) {
        generateGraph("large_perf1", 30, 60, true, random, 1, 15);
        generateGraph("large_perf2", 45, 100, false, random, 1, 20);
        generateGraph("large_perf3", 50, 120, true, random, 1, 25);
        System.out.println("Generated 3 large graphs");
    }

    private static void generateSpecialGraphs(Random random) {
        generateGraph("special_star", 12, 11, false, random, 1, 3);
        generateGraph("special_chain", 10, 9, false, random, 1, 4);
        generateGraph("special_clique", 8, 28, true, random, 1, 2);
        System.out.println("Generated 3 special graphs");
    }

    private static void generateGraph(String name, int nodes, int edges,
                                      boolean allowCycles, Random random,
                                      int minWeight, int maxWeight) {
        List<Edge> edgeList = new ArrayList<>();
        Set<String> existingEdges = new HashSet<>();

        for (int i = 0; i < edges; i++) {
            int u = random.nextInt(nodes);
            int v = random.nextInt(nodes);

            if (u == v || existingEdges.contains(u + "-" + v)) {
                i--;
                continue;
            }

            if (!allowCycles && u >= v) {
                i--;
                continue;
            }

            int weight = minWeight + random.nextInt(maxWeight - minWeight + 1);
            edgeList.add(new Edge(u, v, weight));
            existingEdges.add(u + "-" + v);
        }

        try {
            saveGraphToFile(name, nodes, edgeList);
            System.out.println(name + ".json (" + nodes + " nodes, " + edges + " edges)");
        } catch (IOException e) {
            System.err.println("Error writing " + name + ": " + e.getMessage());
        }
    }

    private static void saveGraphToFile(String name, int nodes, List<Edge> edges) throws IOException {
        File dataDir = new File("data");
        if (!dataDir.exists()) {
            dataDir.mkdirs();
        }

        JsonParser.saveGraphToFile(new Graph(nodes, edges, "edge"), "data/" + name + ".json");
    }
}