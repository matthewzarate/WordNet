package main;
import java.util.*;

public class Graph {
    HashMap<Integer, LinkedList<Integer>> map;

    public Graph() {
        map = new HashMap<>();
    }

    public void addVertex(Integer v) {
        map.put(v, new LinkedList<>());
    }
    public void addEdge(Integer v, Integer w) {
        if (!map.containsKey(v)) {
            throw new UnsupportedOperationException();
        }
        map.get(v).add(w);
    }
    public Set<Integer> retrieveAllVertices() {
        return map.keySet();
    }
    public Iterable<Integer> adjacencyList(Integer v) {
        return map.get(v);
    }

}
