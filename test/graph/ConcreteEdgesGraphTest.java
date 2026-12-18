package graph;

import static org.junit.Assert.*;
import org.junit.Test;

/** Shared graph tests plus tests for immutable Edge and the concrete toString specification. */
public class ConcreteEdgesGraphTest extends GraphInstanceTest {
    @Override public Graph<String> emptyInstance() {
        return new ConcreteEdgesGraph<String>();
    }

    // Edge partitions: positive/zero/negative weight; null/non-null endpoints.
    @Test public void testEdgeGettersAndToString() {
        Edge<String> e = new Edge<>("A", "B", 5);
        assertEquals("A", e.getSource());
        assertEquals("B", e.getTarget());
        assertEquals(5, e.getWeight());
        assertEquals("A -> B (5)", e.toString());
    }

    @Test public void testEdgeZeroWeight() {
        assertEquals(0, new Edge<>("A", "B", 0).getWeight());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEdgeRejectsNegativeWeight() { new Edge<>("A", "B", -1); }

    @Test(expected = IllegalArgumentException.class)
    public void testEdgeRejectsNullSource() { new Edge<String>(null, "B", 1); }

    @Test(expected = IllegalArgumentException.class)
    public void testEdgeRejectsNullTarget() { new Edge<String>("A", null, 1); }

    @Test public void testGraphToString() {
        Graph<String> g = emptyInstance();
        g.add("C");
        g.set("A", "B", 5);
        assertEquals("Vertices: [A, B, C]\nEdges: [A -> B (5)]", g.toString());
    }

    @Test(expected = UnsupportedOperationException.class)
    public void testVerticesUnmodifiable() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.vertices().clear();
    }
}
