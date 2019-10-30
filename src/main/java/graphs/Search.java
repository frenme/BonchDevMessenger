package graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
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
