package graph;

import static org.junit.Assert.*;
import java.util.Collections;
import org.junit.Test;

/** Shared graph tests plus tests of mutable Vertex and the graph's toString. */
public class ConcreteVerticesGraphTest extends GraphInstanceTest {
    @Override public Graph<String> emptyInstance() {
        return new ConcreteVerticesGraph<String>();
    }

    // Vertex partitions: empty/outgoing map; create/update/remove; invalid values.
    @Test public void testNewVertex() {
        Vertex<String> v = new Vertex<>("A");
        assertEquals("A", v.getLabel());
        assertTrue(v.targets().isEmpty());
    }

    @Test public void testVertexCreateUpdateRemove() {
        Vertex<String> v = new Vertex<>("A");
        assertEquals(0, v.setTarget("B", 5));
        assertEquals(5, v.setTarget("B", 8));
        assertEquals(Collections.singletonMap("B", 8), v.targets());
        assertEquals("A -> {B=8}", v.toString());
        assertEquals(8, v.setTarget("B", 0));
        assertEquals(0, v.setTarget("B", 0));
        assertTrue(v.targets().isEmpty());
    }

    @Test public void testVertexMapCopy() {
        Vertex<String> v = new Vertex<>("A");
        v.setTarget("B", 5);
        v.targets().clear();
        assertEquals(Collections.singletonMap("B", 5), v.targets());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testVertexRejectsNullLabel() { new Vertex<String>(null); }

    @Test(expected = IllegalArgumentException.class)
    public void testVertexRejectsNegativeWeight() {
        new Vertex<>("A").setTarget("B", -1);
    }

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
