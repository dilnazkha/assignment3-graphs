import java.util.*;

public class Graph {
    private final Map<Integer, Vertex> vertices;
    private final Map<Integer, List<Integer>> adjacencyList;
    private final boolean directed;

    public Graph(boolean directed) {
        this.directed = directed;
        this.vertices = new LinkedHashMap<>();
        this.adjacencyList = new LinkedHashMap<>();
    }

    public void addVertex(Vertex v) {
        vertices.putIfAbsent(v.getId(), v);
        adjacencyList.putIfAbsent(v.getId(), new ArrayList<>());
    }

    public void addEdge(int from, int to) {
        if (!vertices.containsKey(from) || !vertices.containsKey(to)) {
            throw new IllegalArgumentException("Both vertices must exist before adding an edge.");
        }

        adjacencyList.get(from).add(to);

        if (!directed) {
            adjacencyList.get(to).add(from);
        }
    }

    public void printGraph() {
        System.out.println("Adjacency List:");
        for (int vertexId : adjacencyList.keySet()) {
            System.out.print(vertices.get(vertexId) + " -> ");
            for (int neighborId : adjacencyList.get(vertexId)) {
                System.out.print(vertices.get(neighborId) + " ");
            }
            System.out.println();
        }
    }

    public List<Integer> bfs(int start) {
        validateStartVertex(start);

        List<Integer> traversalOrder = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        // BFS visits vertices level by level using a queue.
        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            traversalOrder.add(current);

            for (int neighbor : adjacencyList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }

        System.out.println("BFS from V" + start + ": " + formatOrder(traversalOrder));
        return traversalOrder;
    }

    public List<Integer> dfs(int start) {
        validateStartVertex(start);

        List<Integer> traversalOrder = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();

        // DFS goes as deep as possible before backtracking.
        dfsRecursive(start, visited, traversalOrder);

        System.out.println("DFS from V" + start + ": " + formatOrder(traversalOrder));
        return traversalOrder;
    }

    private void dfsRecursive(int current, Set<Integer> visited, List<Integer> traversalOrder) {
        visited.add(current);
        traversalOrder.add(current);

        for (int neighbor : adjacencyList.get(current)) {
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited, traversalOrder);
            }
        }
    }

    private void validateStartVertex(int start) {
        if (!vertices.containsKey(start)) {
            throw new IllegalArgumentException("Start vertex does not exist: " + start);
        }
    }

    private String formatOrder(List<Integer> order) {
        StringBuilder builder = new StringBuilder();
        for (int id : order) {
            builder.append("V").append(id).append(" ");
        }
        return builder.toString().trim();
    }

    public int getVertexCount() {
        return vertices.size();
    }

    public int getEdgeCount() {
        int total = 0;
        for (List<Integer> neighbors : adjacencyList.values()) {
            total += neighbors.size();
        }
        return directed ? total : total / 2;
    }
}
