package Graph.Important_Problems;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 3. Breadth-First Search
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P03 {

  static List<Integer> bfs(
    Map<Integer, List<Integer>> g,
    int s
  ) {
    List<Integer> r = new ArrayList<>();
    Set<Integer> v = new HashSet<>();
    ArrayDeque<Integer> q = new ArrayDeque<>();
    v.add(s);
    q.offer(s);
    while (!q.isEmpty()) {
      int x = q.poll();
      r.add(x);
      for (int y : g.getOrDefault(x, List.of()))
        if (v.add(y)) q.offer(y);
    }
    return r;
  }

  static void run() {
    Map<Integer, List<Integer>> g =
      new HashMap<>();
    g.put(0, List.of(1, 2));
    g.put(1, List.of(0, 3));
    g.put(2, List.of(0));
    g.put(3, List.of(1));
    System.out.println(bfs(g, 0));
  }

  public static void main(String[] args) {
    run();
  }
}
