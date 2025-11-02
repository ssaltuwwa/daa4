package graph.model;

public class Metrics {
    private long startTime;
    private long endTime;
    private int dfsVisits;
    private int edgeTraversals;
    private int queueOperations;
    private int relaxOperations;

    public void startTimer() { startTime = System.nanoTime(); }
    public void stopTimer() { endTime = System.nanoTime(); }
    public long getElapsedTime() { return endTime - startTime; }

    public void incrementDfsVisits() { dfsVisits++; }
    public void incrementEdgeTraversals() { edgeTraversals++; }
    public void incrementQueueOperations() { queueOperations++; }
    public void incrementRelaxOperations() { relaxOperations++; }

    // Getters
    public int getDfsVisits() { return dfsVisits; }
    public int getEdgeTraversals() { return edgeTraversals; }
    public int getQueueOperations() { return queueOperations; }
    public int getRelaxOperations() { return relaxOperations; }

    public void printMetrics(String algorithmName) {
        System.out.println(algorithmName + " Metrics:");
        System.out.println("  Time: " + getElapsedTime() + " ns");
        System.out.println("  DFS Visits: " + getDfsVisits());
        System.out.println("  Edge Traversals: " + getEdgeTraversals());
        System.out.println("  Queue Operations: " + getQueueOperations());
        System.out.println("  Relax Operations: " + getRelaxOperations());
    }
}