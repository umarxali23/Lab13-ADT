package graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Graph implementation with a mutable Vertex for each label and outgoing edges. */
public class ConcreteVerticesGraph<L> implements Graph<L> {
    private final List<Vertex<L>> vertices = new ArrayList<>();

    // AF: the list gives all labels; each vertex's outgoing map specifies
    //     the directed edges from that vertex to other labels.
    // RI: no null vertices, labels are unique, and every outgoing edge has
    //     a positive weight and refers to a label in this graph.
    // Rep exposure: mutable Vertex objects are private to the graph and never
    //     returned; collections returned are snapshots; labels are immutable.

    /** Creates an empty graph. */
    public ConcreteVerticesGraph() { checkRep(); }

    /** Checks the graph representation. */
    private void checkRep() {
        Set<L> labels = new HashSet<>();
        for (Vertex<L> v : vertices) {
            if (v == null || !labels.add(v.getLabel()))
                throw new IllegalStateException("Invalid or duplicate vertex");
        }
        for (Vertex<L> v : vertices) {
            for (Map.Entry<L, Integer> edge : v.targets().entrySet()) {
                if (!labels.contains(edge.getKey()) || edge.getValue() <= 0)
                    throw new IllegalStateException("Invalid target or weight");
            }
        }
    }

    /** Rejects a null label. */
    private void requireLabel(L label) {
        if (label == null) throw new IllegalArgumentException("Null label");
    }

    /** Finds the vertex with this label; returns null if absent. */
    private Vertex<L> find(L label) {
        for (Vertex<L> v : vertices)
            if (v.getLabel().equals(label)) return v;
        return null;
    }

    @Override public boolean add(L label) {
        requireLabel(label);
        if (find(label) != null) return false;
        vertices.add(new Vertex<>(label));
        checkRep();
        return true;
    }

    @Override public int set(L source, L target, int weight) {
        requireLabel(source);
        requireLabel(target);
        if (weight < 0) throw new IllegalArgumentException("Negative weight");
        Vertex<L> start = find(source);
        if (weight == 0 && start == null) return 0;
        if (weight > 0) {
            if (start == null) {
                start = new Vertex<>(source);
                vertices.add(start);
            }
            if (find(target) == null) vertices.add(new Vertex<>(target));
        }
        int previous = start.setTarget(target, weight);
        checkRep();
        return previous;
    }

    @Override public boolean remove(L label) {
        requireLabel(label);
        Iterator<Vertex<L>> iterator = vertices.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getLabel().equals(label)) {
                iterator.remove();
                for (Vertex<L> v : vertices) v.setTarget(label, 0);
                checkRep();
                return true;
            }
        }
        return false;
    }

    @Override public Set<L> vertices() {
        Set<L> result = new HashSet<>();
        for (Vertex<L> v : vertices) result.add(v.getLabel());
        return Collections.unmodifiableSet(result);
    }

    @Override public Map<L, Integer> sources(L target) {
        requireLabel(target);
        Map<L, Integer> result = new HashMap<>();
        for (Vertex<L> v : vertices) {
            Integer weight = v.targets().get(target);
            if (weight != null) result.put(v.getLabel(), weight);
        }
        return result;
    }

    @Override public Map<L, Integer> targets(L source) {
        requireLabel(source);
        Vertex<L> v = find(source);
        return v == null ? new HashMap<>() : v.targets();
    }

    /** Returns sorted vertex strings and sorted directed edge descriptions. */
    @Override public String toString() {
        List<String> labels = new ArrayList<>();
        List<String> descriptions = new ArrayList<>();
        for (Vertex<L> vertex : vertices) {
            labels.add(vertex.getLabel().toString());
            for (Map.Entry<L, Integer> edge : vertex.targets().entrySet()) {
                descriptions.add(vertex.getLabel() + " -> " + edge.getKey()
                        + " (" + edge.getValue() + ")");
            }
        }
        Collections.sort(labels);
        Collections.sort(descriptions);
        return "Vertices: " + labels + "\nEdges: " + descriptions;
    }
}

/** Mutable vertex storing its label and outgoing edge weights. */
final class Vertex<L> {
    private final L label;
    private final Map<L, Integer> outgoing = new HashMap<>();

    // AF: a vertex named label, with one outgoing edge to each map key.
    // RI: label and keys are non-null; all outgoing values are positive.
    // Rep exposure: label is immutable; private map is never returned directly.

    /** Creates a vertex with no outgoing edges. */
    public Vertex(L label) {
        if (label == null) throw new IllegalArgumentException("Null label");
        this.label = label;
        checkRep();
    }

    /** Checks that the vertex representation is valid. */
    private void checkRep() {
        if (label == null) throw new IllegalStateException("Null label");
        for (Map.Entry<L, Integer> e : outgoing.entrySet()) {
            if (e.getKey() == null || e.getValue() == null || e.getValue() <= 0)
                throw new IllegalStateException("Invalid outgoing edge");
        }
    }

    /** Returns the vertex label. */
    public L getLabel() { return label; }

    /**
     * Adds/updates an outgoing edge, or removes it when weight is zero.
     * Returns the previous weight, or zero if absent.
     */
    public int setTarget(L target, int weight) {
        if (target == null || weight < 0)
            throw new IllegalArgumentException("Invalid target or weight");
        Integer previous = weight == 0 ? outgoing.remove(target) : outgoing.put(target, weight);
        checkRep();
        return previous == null ? 0 : previous;
    }

    /** Returns a fresh map of outgoing edges. */
    public Map<L, Integer> targets() { return new HashMap<>(outgoing); }

    /** Returns this label and its outgoing edge weights. */
    @Override public String toString() { return label + " -> " + outgoing; }
}
