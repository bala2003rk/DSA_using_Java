package Graph.Implementation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/** Weighted graph with Dijkstra and Prim-style algorithms. */
public class WeightedGraph {
  public static class Edge {
    public final int source;
    public final int destination;
    public final int weight;
    public Edge(int source, int destination, int weight) {
      this.source = source;
      this.destination = destination;
      this.weight = weight;
    }
  }

  private final Map<Integer, List<Edge>> adjacency = new HashMap<>();
  private final boolean directed;

  public WeightedGraph(boolean directed) { this.directed = directed; }
  public WeightedGraph() { this(false); }

  public void addVertex(int vertex) { adjacency.putIfAbsent(vertex, new ArrayList<>()); }

  public void addEdge(int source, int destination, int weight) {
    addVertex(source); addVertex(destination);
    adjacency.get(source).add(new Edge(source, destination, weight));
    if (!directed) adjacency.get(destination).add(new Edge(destination, source, weight));
  }

  public Map<Integer, Integer> dijkstra(int start) {
    if (!adjacency.containsKey(start)) throw new IllegalArgumentException("Unknown start");
    Map<Integer, Integer> distances = new HashMap<>();
    for (int vertex : adjacency.keySet()) distances.put(vertex, Integer.MAX_VALUE);
    distances.put(start, 0);
    PriorityQueue<int[]> queue = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
    queue.offer(new int[]{start, 0});
    while (!queue.isEmpty()) {
      int[] current = queue.poll();
      int vertex = current[0];
      int distance = current[1];
      if (distance != distances.get(vertex)) continue;
      for (Edge edge : adjacency.get(vertex)) {
        long candidate = (long) distance + edge.weight;
        if (candidate < distances.get(edge.destination)) {
          distances.put(edge.destination, (int) candidate);
          queue.offer(new int[]{edge.destination, (int) candidate});
        }
      }
    }
    return distances;
  }

  public int minimumSpanningTreeWeight() {
    if (directed) throw new IllegalStateException("MST requires undirected graph");
    if (adjacency.isEmpty()) return 0;
    int start = adjacency.keySet().iterator().next();
    Map<Integer, Boolean> inTree = new HashMap<>();
    for (int vertex : adjacency.keySet()) inTree.put(vertex, false);
    PriorityQueue<Edge> queue = new PriorityQueue<>(Comparator.comparingInt(edge -> edge.weight));
    inTree.put(start, true);
    queue.addAll(adjacency.get(start));
    int total = 0;
    int count = 1;
    while (!queue.isEmpty() && count < adjacency.size()) {
      Edge edge = queue.poll();
      if (inTree.get(edge.destination)) continue;
      inTree.put(edge.destination, true);
      total += edge.weight;
      count++;
      queue.addAll(adjacency.get(edge.destination));
    }
    if (count != adjacency.size()) throw new IllegalStateException("Graph is disconnected");
    return total;
  }

  public static void main(String[] args) {
    WeightedGraph graph = new WeightedGraph(false);
    graph.addEdge(0,1,4); graph.addEdge(0,2,1); graph.addEdge(2,1,2); graph.addEdge(1,3,1);
    System.out.println(graph.dijkstra(0));
    System.out.println("MST=" + graph.minimumSpanningTreeWeight());
  }
}
