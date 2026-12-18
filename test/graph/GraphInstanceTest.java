package graph;

import static org.junit.Assert.*;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import org.junit.Test;

/**
 * Shared black-box tests. Partition the inputs and graph states:
 * empty/nonempty; new/existing/absent labels; positive/zero weights;
 * edge create/update/delete; incoming/outgoing/self-loop edges;
 * removal with/without incident edges and unknown vertices.
 * Every test obtains a new graph from emptyInstance().
 */
public abstract class GraphInstanceTest {
    /** Returns a fresh empty graph of the implementation under test. */
    public abstract Graph<String> emptyInstance();

    @Test public void testInitialVerticesEmpty() {
        assertTrue(emptyInstance().vertices().isEmpty());
    }

    @Test public void testAddNewAndDuplicate() {
        Graph<String> g = emptyInstance();
        assertTrue(g.add("A"));
        assertFalse(g.add(new String("A")));
        assertTrue(g.add("B"));
        assertEquals(new HashSet<>(Arrays.asList("A", "B")), g.vertices());
    }

    @Test public void testAddEdgeCreatesEndpoints() {
        Graph<String> g = emptyInstance();
        assertEquals(0, g.set("A", "B", 5));
        assertEquals(new HashSet<>(Arrays.asList("A", "B")), g.vertices());
        assertEquals(Collections.singletonMap("B", 5), g.targets("A"));
        assertEquals(Collections.singletonMap("A", 5), g.sources("B"));
    }

    @Test public void testSetUpdatesExistingEdge() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 5);
        assertEquals(5, g.set("A", "B", 9));
        assertEquals(Collections.singletonMap("B", 9), g.targets("A"));
        assertEquals(Collections.singletonMap("A", 9), g.sources("B"));
    }

    @Test public void testSetZeroDeletesEdgeNotVertices() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 4);
        assertEquals(4, g.set("A", "B", 0));
        assertTrue(g.targets("A").isEmpty());
        assertTrue(g.sources("B").isEmpty());
        assertEquals(new HashSet<>(Arrays.asList("A", "B")), g.vertices());
    }

    @Test public void testZeroForAbsentEdgeDoesNotAddVertices() {
        Graph<String> g = emptyInstance();
        assertEquals(0, g.set("A", "B", 0));
        assertTrue(g.vertices().isEmpty());
    }

    @Test public void testDirectionAndMultipleNeighbors() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 3);
        g.set("C", "B", 7);
        g.set("A", "D", 2);
        Map<String, Integer> incoming = g.sources("B");
        assertEquals(2, incoming.size());
        assertEquals(Integer.valueOf(3), incoming.get("A"));
        assertEquals(Integer.valueOf(7), incoming.get("C"));
        Map<String, Integer> outgoing = g.targets("A");
        assertEquals(2, outgoing.size());
        assertEquals(Integer.valueOf(3), outgoing.get("B"));
        assertEquals(Integer.valueOf(2), outgoing.get("D"));
        assertTrue(g.targets("B").isEmpty());
        assertTrue(g.sources("A").isEmpty());
    }

    @Test public void testOppositeDirectionsIndependent() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 2);
        g.set("B", "A", 6);
        g.set("A", "B", 0);
        assertEquals(Collections.singletonMap("A", 6), g.targets("B"));
        assertTrue(g.targets("A").isEmpty());
    }

    @Test public void testRemoveIsolatedAndMissing() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertFalse(g.remove("B"));
        assertTrue(g.remove("A"));
        assertFalse(g.remove("A"));
        assertTrue(g.vertices().isEmpty());
    }

    @Test public void testRemoveVertexWithIncomingAndOutgoingEdges() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 2);
        g.set("B", "C", 4);
        g.set("C", "A", 6);
        assertTrue(g.remove("B"));
        assertEquals(new HashSet<>(Arrays.asList("A", "C")), g.vertices());
        assertTrue(g.targets("A").isEmpty());
        assertTrue(g.sources("C").isEmpty());
        assertEquals(Collections.singletonMap("A", 6), g.targets("C"));
    }

    @Test public void testSelfLoop() {
        Graph<String> g = emptyInstance();
        assertEquals(0, g.set("A", "A", 3));
        assertEquals(Collections.singletonMap("A", 3), g.sources("A"));
        assertEquals(Collections.singletonMap("A", 3), g.targets("A"));
        assertTrue(g.remove("A"));
        assertTrue(g.vertices().isEmpty());
        assertTrue(g.sources("A").isEmpty());
    }

    @Test public void testUnknownAndIsolatedQueries() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertTrue(g.sources("A").isEmpty());
        assertTrue(g.targets("A").isEmpty());
        assertTrue(g.sources("Z").isEmpty());
        assertTrue(g.targets("Z").isEmpty());
    }

    @Test public void testReturnedCollectionsDoNotExposeGraph() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 5);
        // Legal regardless of whether the returned collections are mutable.
        try { g.vertices().clear(); } catch (UnsupportedOperationException ignored) { }
        try { g.sources("B").clear(); } catch (UnsupportedOperationException ignored) { }
        try { g.targets("A").clear(); } catch (UnsupportedOperationException ignored) { }
        assertEquals(new HashSet<>(Arrays.asList("A", "B")), g.vertices());
        assertEquals(Collections.singletonMap("B", 5), g.targets("A"));
    }
}
