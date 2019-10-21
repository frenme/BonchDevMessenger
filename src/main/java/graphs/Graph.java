package graphs;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

public final class Graph {
    private final Map<String, LinkedHashSet<String>> adj;

    public Graph() {
        this.adj = new LinkedHashMap<String, LinkedHashSet<String>>();
    }

    public void addNode(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("empty node name");
        }
        if (!adj.containsKey(name)) {
            adj.put(name, new LinkedHashSet<String>());
        }
    }

    public void addEdge(String from, String to) {
        addNode(from);
        addNode(to);
        adj.get(from).add(to);
        adj.get(to).add(from);
    }

    public List<String> nodes() {
        return new ArrayList<String>(adj.keySet());
    }

    public List<String> neighbors(String name) {
        LinkedHashSet<String> found = adj.get(name);
        if (found == null) {
            return new ArrayList<String>();
        }
        return new ArrayList<String>(found);
    }
}
