package Graph.Important_Problems;

/**
 * 3. Breadth-First Search
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P03 {

  static java.util.List<Integer> bfs(
    java.util.Map<Integer, java.util.List<Integer>> g,
    int s
  ) {
    java.util.List<Integer> r = new java.util.ArrayList<>();
    java.util.Set<Integer> v = new java.util.HashSet<>();
    java.util.ArrayDeque<Integer> q = new java.util.ArrayDeque<>();
    v.add(s);
    q.offer(s);
    while (!q.isEmpty()) {
      int x = q.poll();
      r.add(x);
      for (int y : g.getOrDefault(x, java.util.List.of()))
        if (v.add(y)) q.offer(y);
    }
    return r;
  }

  static void run() {
    java.util.Map<Integer, java.util.List<Integer>> g =
      new java.util.HashMap<>();
    g.put(0, java.util.List.of(1, 2));
    g.put(1, java.util.List.of(0, 3));
    g.put(2, java.util.List.of(0));
    g.put(3, java.util.List.of(1));
    System.out.println(bfs(g, 0));
  }

  public static void main(String[] args) {
    run();
  }
}
