package graph;

import static org.junit.Assert.*;
import org.junit.Test;

/** Tests the static factory: empty graph and separate independent instances. */
public class GraphStaticTest {
    @Test public void testEmpty() {
        Graph<String> g = Graph.empty();
        assertTrue(g.vertices().isEmpty());
    }

    @Test public void testIndependentGraphs() {
        Graph<String> first = Graph.empty();
        Graph<String> second = Graph.empty();
        first.add("A");
        assertTrue(second.vertices().isEmpty());
    }
}
