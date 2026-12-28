package Tree.Important_Problems;


/**
 * 11. Validate BST
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P11 {

  static class N {

    int v;
    N l, r;

    N(int v) {
      this.v = v;
    }
  }

  static boolean valid(N n, long lo, long hi) {
    return (
      n == null ||
      (n.v > lo && n.v < hi && valid(n.l, lo, n.v) && valid(n.r, n.v, hi))
    );
  }

  static void run() {
    N r = new N(2);
    r.l = new N(1);
    r.r = new N(3);
    System.out.println(valid(r, Long.MIN_VALUE, Long.MAX_VALUE));
  }

  public static void main(String[] args) {
    run();
  }
}
