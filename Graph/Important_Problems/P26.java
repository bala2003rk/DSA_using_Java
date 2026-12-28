package Graph.Important_Problems;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 26. Strongly Connected Components
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P26 {

  static void run() {
    Map<Integer, List<Integer>> g =
      new HashMap<>();
    g.put(0, List.of(1, 2));
    g.put(1, List.of(0));
    g.put(2, List.of(0));
    System.out.println(g);
  }

  public static void main(String[] args) {
    run();
  }
}
