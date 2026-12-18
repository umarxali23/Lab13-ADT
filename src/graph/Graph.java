package graph;

import java.util.Map;
import java.util.Set;

/** A mutable directed graph with distinct, immutable vertex labels and positive edge weights. */
public interface Graph<L> {
    /** Returns a new, independent empty graph. */
    static <L> Graph<L> empty() {
        return new ConcreteEdgesGraph<L>();
    }

    /** Adds vertex; returns true if it was not already present. */
    boolean add(L vertex);

    /**
     * Sets the edge weight, adding missing endpoints for a positive weight.
     * Zero deletes an edge without creating vertices. Requires weight >= 0.
     * Returns the old weight, or zero if the edge did not exist.
     */
    int set(L source, L target, int weight);

    /** Removes vertex and all its incident edges, returning whether it existed. */
    boolean remove(L vertex);

    /** Returns a set of all vertex labels. */
    Set<L> vertices();

    /** Returns a map of incoming neighbors to their edge weights. */
    Map<L, Integer> sources(L target);

    /** Returns a map of outgoing neighbors to their edge weights. */
    Map<L, Integer> targets(L source);
}
