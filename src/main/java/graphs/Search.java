package graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class Search {
    private Search() {
    }

    public static List<String> bfs(Graph graph, String start) {
        if (!graph.nodes().contains(start)) {
            throw new IllegalArgumentException("missing node");
        }
        List<String> order = new ArrayList<String>();
        Set<String> seen = new HashSet<String>();
        ArrayDeque<String> queue = new ArrayDeque<String>();
        seen.add(start);
        queue.add(start);
        while (!queue.isEmpty()) {
            String node = queue.removeFirst();
            order.add(node);
            for (String next : graph.neighbors(node)) {
                if (!seen.contains(next)) {
                    seen.add(next);
                    queue.add(next);
                }
            }
        }
        return order;
    }

    public static List<String> dfs(Graph graph, String start) {
        if (!graph.nodes().contains(start)) {
            throw new IllegalArgumentException("missing node");
        }
        List<String> order = new ArrayList<String>();
        Set<String> seen = new HashSet<String>();
        walk(graph, start, seen, order);
        return order;
    }

    public static List<String> shortestPath(Graph graph, String start, String goal) {
        if (!graph.nodes().contains(start) || !graph.nodes().contains(goal)) {
            throw new IllegalArgumentException("missing node");
        }
        Map<String, String> parent = new HashMap<String, String>();
        Set<String> seen = new HashSet<String>();
        ArrayDeque<String> queue = new ArrayDeque<String>();
        seen.add(start);
        queue.add(start);
        parent.put(start, null);
        boolean found = false;
        while (!queue.isEmpty()) {
            String node = queue.removeFirst();
            if (node.equals(goal)) {
                found = true;
                break;
            }
            for (String next : graph.neighbors(node)) {
                if (!seen.contains(next)) {
                    seen.add(next);
                    parent.put(next, node);
                    queue.add(next);
                }
            }
        }
        if (!found) {
            return null;
        }
        List<String> path = new ArrayList<String>();
        String cursor = goal;
        while (cursor != null) {
            path.add(cursor);
            cursor = parent.get(cursor);
        }
        Collections.reverse(path);
        return path;
    }

    public static List<List<String>> components(Graph graph) {
        Graph view = graph;
        if (graph.isDirected()) {
            view = new Graph(false);
            for (String node : graph.nodes()) {
                view.addNode(node);
                for (String next : graph.neighbors(node)) {
                    view.addEdge(node, next);
                }
            }
        }
        List<List<String>> groups = new ArrayList<List<String>>();
        Set<String> seen = new HashSet<String>();
        for (String node : view.nodes()) {
            if (seen.contains(node)) {
                continue;
            }
            List<String> group = bfs(view, node);
            seen.addAll(group);
            groups.add(group);
        }
        return groups;
    }

    private static void walk(Graph graph, String node, Set<String> seen, List<String> order) {
        seen.add(node);
        order.add(node);
        for (String next : graph.neighbors(node)) {
            if (!seen.contains(next)) {
                walk(graph, next, seen, order);
            }
        }
    }
}
