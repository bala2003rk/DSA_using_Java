package Graph.Important_Problems;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 4. Depth-First Search
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P04 {

  static void dfs(
    Map<Integer, List<Integer>> g,
    int x,
    Set<Integer> v
  ) {
    if (!v.add(x)) return;
    System.out.print(x + " ");
    for (int y : g.getOrDefault(x, List.of())) dfs(g, y, v);
  }

  static void run() {
    Map<Integer, List<Integer>> g =
      new HashMap<>();
    g.put(0, List.of(1, 2));
    g.put(1, List.of(0, 3));
    g.put(2, List.of(0));
    g.put(3, List.of(1));
    dfs(g, 0, new HashSet<>());
  }

  public static void main(String[] args) {
    run();
  }
}
