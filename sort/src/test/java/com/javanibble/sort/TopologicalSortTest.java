package com.javanibble.sort;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.javanibble.sort.TopologicalSort.Graph;

@DisplayName("TopologicalSort")
class TopologicalSortTest {

    @Test
    @DisplayName("sorts an empty graph")
    void emptyGraph() {
        assertTrue(TopologicalSort.sort(new Graph()).isEmpty());
    }

    @Test
    @DisplayName("sorts a single vertex without edges")
    void singleVertex() {
        final Graph graph = new Graph();
        graph.addEdge("A", "");
        assertEquals(List.of("A"), TopologicalSort.sort(graph));
    }

    @Test
    @DisplayName("sorts a linear chain of vertices")
    void linearChain() {
        final Graph graph = new Graph();
        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        graph.addEdge("C", "");
        assertEquals(List.of("A", "B", "C"), TopologicalSort.sort(graph));
    }

    @Test
    @DisplayName("places every vertex before its descendants")
    void directedAcyclicGraph() {
        final Graph graph = new Graph();
        graph.addEdge("shirt", "tie", "belt");
        graph.addEdge("tie", "jacket");
        graph.addEdge("pants", "shoes", "belt");
        graph.addEdge("belt", "jacket");
        graph.addEdge("shoes", "");
        graph.addEdge("socks", "shoes");
        graph.addEdge("jacket", "");

        assertEquals(List.of("socks", "pants", "shoes", "shirt", "belt", "tie", "jacket"),
                TopologicalSort.sort(graph));
    }

    @Test
    @DisplayName("rejects a graph that contains a cycle")
    void cyclicGraph() {
        final Graph graph = new Graph();
        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        graph.addEdge("C", "A");

        final RuntimeException exception = assertThrows(RuntimeException.class, () -> TopologicalSort.sort(graph));
        assertEquals("This graph contains a cycle. No linear ordering is possible. Back edge: C -> A",
                exception.getMessage());
    }
}
