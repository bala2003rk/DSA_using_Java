package Graph.Implementation;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

/** Directed/undirected unweighted graph backed by adjacency lists. */
public class AdjacencyListGraph {
  private final Map<Integer, List<Integer>> adjacency = new LinkedHashMap<>();
  private final boolean directed;

  public AdjacencyListGraph(boolean directed) { this.directed = directed; }
  public AdjacencyListGraph() { this(false); }

  public void addVertex(int vertex) { adjacency.putIfAbsent(vertex, new ArrayList<>()); }

  public void addEdge(int source, int destination) {
    addVertex(source);
    addVertex(destination);
    if (!adjacency.get(source).contains(destination)) adjacency.get(source).add(destination);
    if (!directed && source != destination && !adjacency.get(destination).contains(source)) {
      adjacency.get(destination).add(source);
    }
  }

  public void removeEdge(int source, int destination) {
    if (adjacency.containsKey(source)) adjacency.get(source).remove(Integer.valueOf(destination));
    if (!directed && adjacency.containsKey(destination)) adjacency.get(destination).remove(Integer.valueOf(source));
  }

  public void removeVertex(int vertex) {
    adjacency.remove(vertex);
    for (List<Integer> neighbors : adjacency.values()) neighbors.remove(Integer.valueOf(vertex));
  }

  public List<Integer> neighbors(int vertex) {
    return adjacency.containsKey(vertex) ? new ArrayList<>(adjacency.get(vertex)) : Collections.emptyList();
  }

  public Set<Integer> vertices() { return new HashSet<>(adjacency.keySet()); }
  public int vertexCount() { return adjacency.size(); }
  public int edgeCount() {
    int count = adjacency.values().stream().mapToInt(List::size).sum();
    return directed ? count : count / 2;
  }
  public boolean hasEdge(int source, int destination) {
    return adjacency.containsKey(source) && adjacency.get(source).contains(destination);
  }

  public List<Integer> bfs(int start) {
    ensureVertex(start);
    List<Integer> order = new ArrayList<>();
    Set<Integer> visited = new HashSet<>();
    ArrayDeque<Integer> queue = new ArrayDeque<>();
    visited.add(start);
    queue.offer(start);
    while (!queue.isEmpty()) {
      int vertex = queue.poll();
      order.add(vertex);
      for (int neighbor : adjacency.get(vertex)) {
        if (visited.add(neighbor)) queue.offer(neighbor);
      }
    }
    return order;
  }

  public List<Integer> dfs(int start) {
    ensureVertex(start);
    List<Integer> order = new ArrayList<>();
    dfs(start, new HashSet<>(), order);
    return order;
  }

  private void dfs(int vertex, Set<Integer> visited, List<Integer> order) {
    visited.add(vertex);
    order.add(vertex);
    for (int neighbor : adjacency.get(vertex)) {
      if (visited.add(neighbor)) dfs(neighbor, visited, order);
    }
  }

  public boolean hasPath(int start, int destination) {
    if (!adjacency.containsKey(start) || !adjacency.containsKey(destination)) return false;
    Set<Integer> visited = new HashSet<>();
    ArrayDeque<Integer> queue = new ArrayDeque<>();
    queue.offer(start);
    visited.add(start);
    while (!queue.isEmpty()) {
      int vertex = queue.poll();
      if (vertex == destination) return true;
      for (int neighbor : adjacency.get(vertex)) if (visited.add(neighbor)) queue.offer(neighbor);
    }
    return false;
  }

  public boolean hasCycle() {
    if (directed) return directedCycle();
    Set<Integer> visited = new HashSet<>();
    for (int vertex : adjacency.keySet()) {
      if (!visited.contains(vertex) && undirectedCycle(vertex, -1, visited)) return true;
    }
    return false;
  }

  private boolean undirectedCycle(int vertex, int parent, Set<Integer> visited) {
    visited.add(vertex);
    for (int neighbor : adjacency.get(vertex)) {
      if (!visited.contains(neighbor)) {
        if (undirectedCycle(neighbor, vertex, visited)) return true;
      } else if (neighbor != parent) return true;
    }
    return false;
  }

  private boolean directedCycle() {
    int[] state = new int[adjacency.size()];
    Map<Integer, Integer> indices = new HashMap<>();
    int index = 0;
    for (int vertex : adjacency.keySet()) indices.put(vertex, index++);
    for (int vertex : adjacency.keySet()) {
      if (state[indices.get(vertex)] == 0 && directedCycle(vertex, state, indices)) return true;
    }
    return false;
  }

  private boolean directedCycle(int vertex, int[] state, Map<Integer, Integer> indices) {
    int index = indices.get(vertex);
    state[index] = 1;
    for (int neighbor : adjacency.get(vertex)) {
      int neighborIndex = indices.get(neighbor);
      if (state[neighborIndex] == 1) return true;
      if (state[neighborIndex] == 0 && directedCycle(neighbor, state, indices)) return true;
    }
    state[index] = 2;
    return false;
  }

  public List<Integer> topologicalSort() {
    if (!directed) throw new IllegalStateException("Topological sort requires a directed graph");
    Map<Integer, Integer> indegree = new HashMap<>();
    for (int vertex : adjacency.keySet()) indegree.put(vertex, 0);
    for (List<Integer> neighbors : adjacency.values()) for (int neighbor : neighbors) indegree.put(neighbor, indegree.get(neighbor) + 1);
    ArrayDeque<Integer> queue = new ArrayDeque<>();
    for (int vertex : indegree.keySet()) if (indegree.get(vertex) == 0) queue.offer(vertex);
    List<Integer> order = new ArrayList<>();
    while (!queue.isEmpty()) {
      int vertex = queue.poll();
      order.add(vertex);
      for (int neighbor : adjacency.get(vertex)) {
        indegree.put(neighbor, indegree.get(neighbor) - 1);
        if (indegree.get(neighbor) == 0) queue.offer(neighbor);
      }
    }
    if (order.size() != adjacency.size()) throw new IllegalStateException("Graph contains a cycle");
    return order;
  }

  public Map<Integer, Integer> shortestDistances(int start) {
    ensureVertex(start);
    Map<Integer, Integer> distance = new HashMap<>();
    for (int vertex : adjacency.keySet()) distance.put(vertex, Integer.MAX_VALUE);
    distance.put(start, 0);
    ArrayDeque<Integer> queue = new ArrayDeque<>();
    queue.offer(start);
    while (!queue.isEmpty()) {
      int vertex = queue.poll();
      for (int neighbor : adjacency.get(vertex)) {
        if (distance.get(neighbor) == Integer.MAX_VALUE) {
          distance.put(neighbor, distance.get(vertex) + 1);
          queue.offer(neighbor);
        }
      }
    }
    return distance;
  }

  private void ensureVertex(int vertex) {
    if (!adjacency.containsKey(vertex)) throw new IllegalArgumentException("Unknown vertex: " + vertex);
  }

  public static void main(String[] args) {
    AdjacencyListGraph graph = new AdjacencyListGraph(false);
    graph.addEdge(0,1); graph.addEdge(0,2); graph.addEdge(1,2); graph.addEdge(2,3);
    System.out.println("BFS=" + graph.bfs(0));
    System.out.println("DFS=" + graph.dfs(0));
    System.out.println("Cycle=" + graph.hasCycle());
  }
}
