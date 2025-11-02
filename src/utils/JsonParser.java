package utils;

import graph.model.Graph;
import graph.model.Edge;

import java.io.*;
import java.util.*;

public class JsonParser {

    public static Graph loadGraphFromFile(String filename) throws IOException {
        List<Edge> edges = new ArrayList<>();
        int n = 0;
        int source = 0;
        String weightModel = "edge";

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            StringBuilder jsonContent = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                jsonContent.append(line.trim());
            }

            String json = jsonContent.toString();

            // Parse n
            int nIndex = json.indexOf("\"n\":");
            if (nIndex != -1) {
                int nStart = json.indexOf(":", nIndex) + 1;
                int nEnd = json.indexOf(",", nStart);
                if (nEnd == -1) nEnd = json.indexOf("}", nStart);
                n = Integer.parseInt(json.substring(nStart, nEnd).trim());
            }

            // Parse source
            int sourceIndex = json.indexOf("\"source\":");
            if (sourceIndex != -1) {
                int sourceStart = json.indexOf(":", sourceIndex) + 1;
                int sourceEnd = json.indexOf(",", sourceStart);
                if (sourceEnd == -1) sourceEnd = json.indexOf("}", sourceStart);
                source = Integer.parseInt(json.substring(sourceStart, sourceEnd).trim());
            }

            // Parse edges array
            int edgesStart = json.indexOf("\"edges\":[") + 8;
            int edgesEnd = json.indexOf("]", edgesStart);
            if (edgesStart >= 8 && edgesEnd > edgesStart) {
                String edgesStr = json.substring(edgesStart, edgesEnd);

                int edgeStart = 0;
                while ((edgeStart = edgesStr.indexOf("{", edgeStart)) != -1) {
                    int edgeEnd = edgesStr.indexOf("}", edgeStart);
                    if (edgeEnd == -1) break;

                    String edgeStr = edgesStr.substring(edgeStart, edgeEnd + 1);

                    int u = extractIntValue(edgeStr, "u");
                    int v = extractIntValue(edgeStr, "v");
                    int w = extractIntValue(edgeStr, "w");

                    edges.add(new Edge(u, v, w));
                    edgeStart = edgeEnd + 1;
                }
            }
        } catch (Exception e) {
            throw new IOException("Failed to parse JSON file: " + filename, e);
        }

        return new Graph(n, edges, weightModel);
    }

    private static int extractIntValue(String str, String key) {
        try {
            int keyIndex = str.indexOf("\"" + key + "\":");
            if (keyIndex == -1) return 0;

            int valueStart = str.indexOf(":", keyIndex) + 1;
            int valueEnd = str.indexOf(",", valueStart);
            if (valueEnd == -1) valueEnd = str.indexOf("}", valueStart);

            String valueStr = str.substring(valueStart, valueEnd).trim();
            return Integer.parseInt(valueStr);
        } catch (Exception e) {
            return 0;
        }
    }

    public static void saveGraphToFile(Graph graph, String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("{");
            writer.println("  \"directed\": true,");
            writer.println("  \"n\": " + graph.getN() + ",");
            writer.println("  \"edges\": [");

            List<Edge> edges = graph.getEdges();
            for (int i = 0; i < edges.size(); i++) {
                Edge e = edges.get(i);
                writer.print("    {\"u\": " + e.u + ", \"v\": " + e.v + ", \"w\": " + e.w + "}");
                if (i < edges.size() - 1) writer.println(",");
                else writer.println();
            }

            writer.println("  ],");
            writer.println("  \"source\": 0,");
            writer.println("  \"weight_model\": \"edge\"");
            writer.println("}");
        }
    }
}