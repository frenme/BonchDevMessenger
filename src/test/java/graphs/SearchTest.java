package graphs;

import org.junit.Test;

import java.io.File;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class SearchTest {
    private static Graph sample() {
        Graph graph = new Graph(false);
        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        graph.addEdge("C", "D");
        graph.addEdge("A", "D");
        graph.addEdge("E", "F");
        graph.addNode("G");
        return graph;
    }

    @Test
    public void bfsOrder() {
        assertEquals(Arrays.asList("A", "B", "D", "C"), Search.bfs(sample(), "A"));
    }

    @Test
    public void dfsOrder() {
        assertEquals(Arrays.asList("A", "B", "C", "D"), Search.dfs(sample(), "A"));
    }

    @Test
    public void shortestPath() {
        assertEquals(Arrays.asList("A", "B", "C"), Search.shortestPath(sample(), "A", "C"));
        assertEquals(Arrays.asList("A"), Search.shortestPath(sample(), "A", "A"));
    }

    @Test
    public void missingPath() {
        assertNull(Search.shortestPath(sample(), "A", "E"));
    }

    @Test
    public void weakComponents() {
        List<List<String>> groups = Search.components(sample());
        assertEquals(3, groups.size());
        assertEquals(Arrays.asList("A", "B", "D", "C"), groups.get(0));
        assertEquals(Arrays.asList("E", "F"), groups.get(1));
        assertEquals(Arrays.asList("G"), groups.get(2));
    }

    @Test
    public void directedPathDoesNotWalkBackward() {
        Graph graph = new Graph(true);
        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        assertEquals(Arrays.asList("A", "B", "C"), Search.shortestPath(graph, "A", "C"));
        assertNull(Search.shortestPath(graph, "C", "A"));
        List<List<String>> groups = Search.components(graph);
        assertEquals(1, groups.size());
        assertEquals(Arrays.asList("A", "B", "C"), groups.get(0));
    }

    @Test
    public void loaderReadsSample() throws Exception {
        Graph graph = GraphLoader.load("examples/sample.txt");
        assertEquals(Arrays.asList("A", "B", "D", "C"), Search.bfs(graph, "A"));
        assertNull(Search.shortestPath(graph, "A", "G"));
    }

    @Test
    public void loaderRejectsBadType() throws Exception {
        File file = File.createTempFile("graph", ".txt");
        file.deleteOnExit();
        java.nio.file.Files.write(file.toPath(), "sideways\nA B\n".getBytes("UTF-8"));
        try {
            GraphLoader.load(file.getAbsolutePath());
            org.junit.Assert.fail("expected io error");
        } catch (java.io.IOException ex) {
            org.junit.Assert.assertTrue(ex.getMessage().contains("graph type"));
        }
    }
}
