package graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Graph implementation that stores vertex labels and a separate edge list. */
public class ConcreteEdgesGraph<L> implements Graph<L> {
    private final Set<L> vertices = new HashSet<>();
    private final List<Edge<L>> edges = new ArrayList<>();

    // AF: vertices are the graph's labels; each Edge represents source -> target
    //     with its stored weight.
    // RI: vertices and edges contain no nulls. Each edge has weight > 0,
    //     both endpoints occur in vertices, and each ordered pair occurs once.
    // Rep exposure: all fields are private; labels are immutable by Graph's
    //     contract; Edge is immutable; observers return fresh collections.

    /** Creates an empty graph. */
    public ConcreteEdgesGraph() { checkRep(); }

    /** Checks that the graph representation is valid. */
    private void checkRep() {
        if (vertices.contains(null)) throw new IllegalStateException("Null vertex");
        Map<L, Set<L>> seen = new HashMap<>();
        for (Edge<L> edge : edges) {
            if (edge == null || edge.getWeight() <= 0
                    || !vertices.contains(edge.getSource())
                    || !vertices.contains(edge.getTarget())) {
                throw new IllegalStateException("Invalid edge");
            }
            if (!seen.computeIfAbsent(edge.getSource(), k -> new HashSet<>())
                    .add(edge.getTarget())) {
                throw new IllegalStateException("Duplicate directed edge");
            }
        }
    }

    /** Rejects a null vertex label. */
    private void requireLabel(L label) {
        if (label == null) throw new IllegalArgumentException("Null label");
    }

    @Override public boolean add(L vertex) {
        requireLabel(vertex);
        boolean added = vertices.add(vertex);
        checkRep();
        return added;
    }

    @Override public int set(L source, L target, int weight) {
        requireLabel(source);
        requireLabel(target);
        if (weight < 0) throw new IllegalArgumentException("Negative weight");
        int previous = 0;
        Iterator<Edge<L>> iterator = edges.iterator();
        while (iterator.hasNext()) {
            Edge<L> edge = iterator.next();
            if (edge.getSource().equals(source) && edge.getTarget().equals(target)) {
                previous = edge.getWeight();
                iterator.remove();
                break;
            }
        }
        if (weight > 0) {
            vertices.add(source);
            vertices.add(target);
            edges.add(new Edge<>(source, target, weight));
        }
        checkRep();
        return previous;
    }

    @Override public boolean remove(L vertex) {
        requireLabel(vertex);
        boolean removed = vertices.remove(vertex);
        if (removed) {
            edges.removeIf(edge -> edge.getSource().equals(vertex)
                    || edge.getTarget().equals(vertex));
        }
        checkRep();
        return removed;
    }

    @Override public Set<L> vertices() {
        return Collections.unmodifiableSet(new HashSet<>(vertices));
    }

    @Override public Map<L, Integer> sources(L target) {
        requireLabel(target);
        Map<L, Integer> result = new HashMap<>();
        for (Edge<L> edge : edges)
            if (edge.getTarget().equals(target)) result.put(edge.getSource(), edge.getWeight());
        return result;
    }

    @Override public Map<L, Integer> targets(L source) {
        requireLabel(source);
        Map<L, Integer> result = new HashMap<>();
        for (Edge<L> edge : edges)
            if (edge.getSource().equals(source)) result.put(edge.getTarget(), edge.getWeight());
        return result;
    }

    /** Returns sorted vertex strings and sorted directed edge descriptions. */
    @Override public String toString() {
        List<String> labels = new ArrayList<>();
        for (L vertex : vertices) labels.add(vertex.toString());
        List<String> descriptions = new ArrayList<>();
        for (Edge<L> edge : edges) descriptions.add(edge.toString());
        Collections.sort(labels);
        Collections.sort(descriptions);
        return "Vertices: " + labels + "\nEdges: " + descriptions;
    }
}

/** Immutable directed edge with a nonnegative weight. Stored graph edges have positive weights. */
final class Edge<L> {
    private final L source;
    private final L target;
    private final int weight;

    // AF: directed edge from source to target with the given weight.
    // RI: source and target are non-null; weight >= 0.
    // Rep exposure: fields are private and final, and labels are immutable.

    /** Creates an edge; rejects null endpoints and negative weights. */
    public Edge(L source, L target, int weight) {
        if (source == null || target == null || weight < 0)
            throw new IllegalArgumentException("Invalid edge");
        this.source = source;
        this.target = target;
        this.weight = weight;
        checkRep();
    }

    /** Checks the edge representation. */
    private void checkRep() {
        if (source == null || target == null || weight < 0)
            throw new IllegalStateException("Invalid edge");
    }

    /** Returns the starting label. */
    public L getSource() { return source; }
    /** Returns the ending label. */
    public L getTarget() { return target; }
    /** Returns the edge weight. */
    public int getWeight() { return weight; }
    /** Returns a description in source -> target (weight) format. */
    @Override public String toString() { return source + " -> " + target + " (" + weight + ")"; }
}
