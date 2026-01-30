package main;

import java.util.HashSet;

public class DepthFirstPaths {
    HashSet<Integer> markedSet;
    private int s;
    private Graph G;
    public DepthFirstPaths() {
        markedSet = new HashSet<>();
    }
    public HashSet<Integer> getPaths(Graph G, int s) {
        markedSet.add(s);
        for (Integer child : G.adjacencyList(s)) {
            if (!markedSet.contains(child)) {
                getPaths(G, child);
            }
        }
        return markedSet;
    }
}
