import java.util.*;

public class Experiment {
    private final List<String> results;

    public Experiment() {
        this.results = new ArrayList<>();
    }

    public void runTraversals(Graph g) {
        System.out.println("\nGraph size: " + g.getVertexCount() + " vertices, " + g.getEdgeCount() + " edges");

        boolean showOrder = g.getVertexCount() <= 10;

        long bfsStart = System.nanoTime();
        if (showOrder) {
            g.bfs(0);
        } else {
            g.bfs(0);
        }
        long bfsEnd = System.nanoTime();
        long bfsTime = bfsEnd - bfsStart;

        long dfsStart = System.nanoTime();
        if (showOrder) {
            g.dfs(0);
        } else {
            g.dfs(0);
        }
        long dfsEnd = System.nanoTime();
        long dfsTime = dfsEnd - dfsStart;

        results.add(g.getVertexCount() + " vertices | BFS: " + bfsTime + " ns | DFS: " + dfsTime + " ns");
        System.out.println("BFS time: " + bfsTime + " ns");
        System.out.println("DFS time: " + dfsTime + " ns");
    }

    public void runMultipleTests() {
        int[] sizes = {10, 30, 100};

        for (int size : sizes) {
            Graph graph = createGraph(size);

            if (size == 10) {
                graph.printGraph();
            }

            runTraversals(graph);
        }
    }

    private Graph createGraph(int size) {
        Graph graph = new Graph(false);

        for (int i = 0; i < size; i++) {
            graph.addVertex(new Vertex(i));
        }

        // Connect each vertex to the next one to make sure the graph is connected.
        for (int i = 0; i < size - 1; i++) {
            graph.addEdge(i, i + 1);
        }

        // Add extra edges to create a richer structure.
        for (int i = 0; i < size - 3; i += 3) {
            graph.addEdge(i, i + 3);
        }

        return graph;
    }

    public void printResults() {
        System.out.println("\nPerformance Results:");
        for (String result : results) {
            System.out.println(result);
        }
    }
}
