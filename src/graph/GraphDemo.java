package graph;

import java.util.TreeMap;

/** Demonstrates the same operations with both representations. */
public class GraphDemo {
    /** Runs both graphs for easy console verification. */
    public static void main(String[] args) {
        demonstrate("ConcreteEdgesGraph", new ConcreteEdgesGraph<String>());
        System.out.println();
        demonstrate("ConcreteVerticesGraph", new ConcreteVerticesGraph<String>());
    }

    /** Performs representative graph operations and prints their results. */
    private static void demonstrate(String name, Graph<String> graph) {
        System.out.println("=== " + name + " ===");
        System.out.println("Add A: " + graph.add("A"));
        System.out.println("Add A again: " + graph.add("A"));
        System.out.println("Set A -> B (5), old: " + graph.set("A", "B", 5));
        System.out.println("Set B -> C (3), old: " + graph.set("B", "C", 3));
        System.out.println("Update A -> B (7), old: " + graph.set("A", "B", 7));
        System.out.println("Sources of B: " + new TreeMap<>(graph.sources("B")));
        System.out.println("Targets of A: " + new TreeMap<>(graph.targets("A")));
        System.out.println(graph);
        System.out.println("Delete A -> B, old: " + graph.set("A", "B", 0));
        System.out.println("Remove B: " + graph.remove("B"));
        System.out.println(graph);
    }
}
