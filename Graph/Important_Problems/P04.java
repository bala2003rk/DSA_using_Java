package Graph.Important_Problems;

/**
 * 4. Depth-First Search
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P04 {

  static void dfs(
    java.util.Map<Integer, java.util.List<Integer>> g,
    int x,
    java.util.Set<Integer> v
  ) {
    if (!v.add(x)) return;
    System.out.print(x + " ");
    for (int y : g.getOrDefault(x, java.util.List.of())) dfs(g, y, v);
  }

  static void run() {
    java.util.Map<Integer, java.util.List<Integer>> g =
      new java.util.HashMap<>();
    g.put(0, java.util.List.of(1, 2));
    g.put(1, java.util.List.of(0, 3));
    g.put(2, java.util.List.of(0));
    g.put(3, java.util.List.of(1));
    dfs(g, 0, new java.util.HashSet<>());
  }

  public static void main(String[] args) {
    run();
  }
}
