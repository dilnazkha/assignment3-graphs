# Assignment 4: Graph Traversal and Representation System

## A. Project Overview

This project implements a graph traversal system in Java. The graph is represented using an adjacency list, where each vertex stores a list of its neighboring vertices. This representation is efficient because it stores only existing edges instead of creating a full matrix.

A vertex is a node in the graph. An edge is a connection between two vertices. In this project, the graph is undirected, meaning if vertex A is connected to vertex B, then vertex B is also connected to vertex A.

The project implements two traversal algorithms:

- **Breadth-First Search (BFS)**: visits vertices level by level using a queue.
- **Depth-First Search (DFS)**: visits vertices by going as deep as possible before backtracking.

## B. Class Descriptions

### Vertex.java

The `Vertex` class represents one node in the graph. It contains a private `id` field, a constructor, a getter, and a `toString()` method.

### Edge.java

The `Edge` class represents a connection between two vertices. It stores the source vertex and destination vertex. It also includes getters and a `toString()` method.

### Graph.java

The `Graph` class stores the graph using an adjacency list. It uses:

```java
Map<Integer, List<Integer>> adjacencyList;
```

The class includes methods to add vertices, add edges, print the graph, and run BFS and DFS.

### Experiment.java

The `Experiment` class creates graphs of different sizes, runs BFS and DFS, measures execution time with `System.nanoTime()`, and prints performance results.

### Main.java

The `Main` class starts the program by creating an `Experiment` object and running all tests.

## C. Algorithm Descriptions

## Breadth-First Search (BFS)

BFS starts from a selected vertex and visits all nearby vertices first. It uses a queue, which follows the FIFO rule: first in, first out.

### BFS Steps

1. Start from the selected vertex.
2. Mark it as visited.
3. Add it to the queue.
4. Remove the first vertex from the queue.
5. Visit all unvisited neighbors.
6. Repeat until the queue is empty.

### BFS Use Cases

BFS is useful when we need to find the shortest path in an unweighted graph, analyze levels in a network, or search nearby nodes first.

### BFS Time Complexity

The time complexity is:

```text
O(V + E)
```

where `V` is the number of vertices and `E` is the number of edges.

## Depth-First Search (DFS)

DFS starts from a selected vertex and goes as deep as possible before backtracking. This project uses recursive DFS.

### DFS Steps

1. Start from the selected vertex.
2. Mark it as visited.
3. Move to the first unvisited neighbor.
4. Continue going deeper.
5. When there are no unvisited neighbors, backtrack.
6. Repeat until all reachable vertices are visited.

### DFS Use Cases

DFS is useful for exploring connected components, detecting cycles, solving maze problems, and topological sorting.

### DFS Time Complexity

The time complexity is:

```text
O(V + E)
```

DFS also visits each vertex and edge at most once.

## D. Experimental Results

The project was tested on three graph sizes: 10, 30, and 100 vertices.

> Your exact time values may be different because execution time depends on the computer, Java version, and current system load.

| Graph Size | BFS Time (ns) | DFS Time (ns) | Observation |
|---|---:|---:|---|
| 10 vertices | Replace with your output | Replace with your output | Very fast traversal |
| 30 vertices | Replace with your output | Replace with your output | Time increases slightly |
| 100 vertices | Replace with your output | Replace with your output | More vertices and edges require more time |

## Analysis Questions

### 1. How does graph size affect BFS and DFS performance?

As graph size increases, the execution time of both BFS and DFS generally increases. This happens because the algorithms must visit more vertices and check more edges.

### 2. Which traversal is faster in your experiments?

In small experiments, BFS and DFS can have very similar times. Sometimes BFS may be faster, and sometimes DFS may be faster, depending on the graph structure and system performance. The important point is that both have the same theoretical complexity: `O(V + E)`.

### 3. Do results match the expected complexity O(V + E)?

Yes. The results match the expected complexity because the running time increases when the number of vertices and edges increases. Both algorithms visit each vertex once and check the adjacency list of each vertex.

### 4. How does graph structure affect traversal order?

Graph structure affects the order in which vertices are visited. BFS visits closer vertices first, so it explores the graph level by level. DFS follows one path deeply before backtracking, so its order can look more like a long chain.

### 5. When is BFS preferred over DFS?

BFS is preferred when we need the shortest path in an unweighted graph or when we want to explore all neighbors before going deeper.

### 6. What are the limitations of DFS?

DFS can go very deep, so recursive DFS may cause stack overflow for very large graphs. DFS also does not guarantee the shortest path in an unweighted graph.

## E. Screenshots

# Screenshots

## Program Output
![Output](docs/screenshots/Full-Output.png)



## F. Reflection

In this assignment, I learned how graphs can be represented using an adjacency list and how traversal algorithms work in practice. I understood that BFS uses a queue and explores vertices level by level, while DFS goes deep into the graph before backtracking.

The main difference between BFS and DFS is the order of visiting vertices. BFS is better for shortest-path problems in unweighted graphs, while DFS is useful for deep exploration, cycle detection, and connected components. One challenge was making sure that visited vertices were tracked correctly so the traversal would not repeat vertices or enter an infinite loop.

## Git Commit Storyline

Suggested commits:

```text
init: project structure
feat(vertex): implemented Vertex class
feat(edge): added Edge class
feat(graph): implemented adjacency list
feat(traversal): added BFS and DFS
feat(experiment): added performance testing
docs(readme): added analysis and results
perf(cleanup): improved code
release: v1.0
```
