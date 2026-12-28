package Graph.Important_Problems;

/**
 * 26. Strongly Connected Components
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P26 {

  static void run() {
    java.util.Map<Integer, java.util.List<Integer>> g =
      new java.util.HashMap<>();
    g.put(0, java.util.List.of(1, 2));
    g.put(1, java.util.List.of(0));
    g.put(2, java.util.List.of(0));
    System.out.println(g);
  }

  public static void main(String[] args) {
    run();
  }
}
