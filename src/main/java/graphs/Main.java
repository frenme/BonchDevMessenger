package graphs;

import java.util.List;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("usage: java -jar graphs-1.0.jar <file> <bfs|dfs|path|components> [start] [goal]");
            System.exit(2);
            return;
        }
        try {
            Graph graph = GraphLoader.load(args[0]);
            String command = args[1];
            if ("bfs".equals(command) || "dfs".equals(command)) {
                if (args.length != 3) {
                    throw new IllegalArgumentException("need a start node");
                }
                List<String> order = "bfs".equals(command) ? Search.bfs(graph, args[2]) : Search.dfs(graph, args[2]);
                printList(order);
            } else if ("path".equals(command)) {
                if (args.length != 4) {
                    throw new IllegalArgumentException("need start and goal");
                }
                List<String> path = Search.shortestPath(graph, args[2], args[3]);
                if (path == null) {
                    System.out.println("no path");
                } else {
                    printList(path);
                }
            } else if ("components".equals(command)) {
                for (List<String> group : Search.components(graph)) {
                    printList(group);
                }
            } else {
                throw new IllegalArgumentException("unknown command");
            }
        } catch (Exception ex) {
            System.out.println("error: " + ex.getMessage());
            System.exit(1);
        }
    }

    private static void printList(List<String> items) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < items.size(); i++) {
            if (i > 0) {
                builder.append(' ');
            }
            builder.append(items.get(i));
        }
        System.out.println(builder.toString());
    }
}
