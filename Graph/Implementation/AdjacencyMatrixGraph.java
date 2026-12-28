package Graph.Implementation;

/** Graph backed by a fixed-size adjacency matrix. */
public class AdjacencyMatrixGraph {
  private final boolean[][] adjacency;
  private final boolean directed;

  public AdjacencyMatrixGraph(int vertices, boolean directed) {
    if (vertices <= 0) throw new IllegalArgumentException("Vertices must be positive");
    adjacency = new boolean[vertices][vertices];
    this.directed = directed;
  }

  public void addEdge(int source, int destination) {
    validate(source); validate(destination);
    adjacency[source][destination] = true;
    if (!directed) adjacency[destination][source] = true;
  }

  public void removeEdge(int source, int destination) {
    validate(source); validate(destination);
    adjacency[source][destination] = false;
    if (!directed) adjacency[destination][source] = false;
  }

  public boolean hasEdge(int source, int destination) {
    validate(source); validate(destination);
    return adjacency[source][destination];
  }

  public int vertexCount() { return adjacency.length; }
  public int degree(int vertex) {
    validate(vertex);
    int degree = 0;
    for (boolean connected : adjacency[vertex]) if (connected) degree++;
    if (!directed) return degree;
    for (int i = 0; i < adjacency.length; i++) if (adjacency[i][vertex]) degree++;
    return degree;
  }

  public int edgeCount() {
    int count = 0;
    for (boolean[] row : adjacency) for (boolean connected : row) if (connected) count++;
    return directed ? count : count / 2;
  }

  public void display() {
    for (boolean[] row : adjacency) {
      for (boolean connected : row) System.out.print((connected ? 1 : 0) + " ");
      System.out.println();
    }
  }

  private void validate(int vertex) {
    if (vertex < 0 || vertex >= adjacency.length) throw new IndexOutOfBoundsException("Invalid vertex");
  }

  public static void main(String[] args) {
    AdjacencyMatrixGraph graph = new AdjacencyMatrixGraph(4, false);
    graph.addEdge(0,1); graph.addEdge(0,2); graph.addEdge(2,3);
    graph.display();
  }
}
