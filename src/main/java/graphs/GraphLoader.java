package graphs;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public final class GraphLoader {
    private GraphLoader() {
    }

    public static Graph load(String path) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(path), "UTF-8"));
        try {
            String header = null;
            List<String> rows = new ArrayList<String>();
            String line;
            int lineNo = 0;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }
                if (header == null) {
                    header = trimmed;
                } else {
                    rows.add(lineNo + ":" + trimmed);
                }
            }
            if (header == null) {
                throw new IOException("missing graph type");
            }
            boolean directed;
            if ("undirected".equals(header)) {
                directed = false;
            } else if ("directed".equals(header)) {
                directed = true;
            } else {
                throw new IOException("graph type must be directed or undirected");
            }
            Graph graph = new Graph(directed);
            for (String row : rows) {
                int colon = row.indexOf(':');
                int number = Integer.parseInt(row.substring(0, colon));
                String body = row.substring(colon + 1);
                String[] parts = body.split("\\s+");
                if (parts.length == 1) {
                    graph.addNode(parts[0]);
                } else if (parts.length == 2) {
                    graph.addEdge(parts[0], parts[1]);
                } else {
                    throw new IOException("bad edge on line " + number);
                }
            }
            return graph;
        } finally {
            reader.close();
        }
    }
}
