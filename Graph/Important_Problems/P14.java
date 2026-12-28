package Graph.Important_Problems;


/**
 * 14. Disjoint Set Union
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P14 {

  static int[] p;

  static int find(int x) {
    return p[x] == x ? x : (p[x] = find(p[x]));
  }

  static void union(int a, int b) {
    a = find(a);
    b = find(b);
    if (a != b) p[a] = b;
  }

  static void run() {
    p = new int[] { 0, 1, 2, 3, 4 };
    union(0, 1);
    union(1, 2);
    System.out.println(find(0) == find(2));
  }

  public static void main(String[] args) {
    run();
  }
}
