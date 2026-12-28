package Tree.Important_Problems;


/**
 * 12. Lowest Common Ancestor
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P12 {

  static class N {

    int v;
    N l, r;

    N(int v) {
      this.v = v;
    }
  }

  static int lca(N r, int a, int b) {
    while (r != null) {
      if (a < r.v && b < r.v) r = r.l;
      else if (a > r.v && b > r.v) r = r.r;
      else return r.v;
    }
    return -1;
  }

  static void run() {
    N r = new N(6);
    r.l = new N(2);
    r.r = new N(8);
    r.l.l = new N(0);
    r.l.r = new N(4);
    System.out.println(lca(r, 2, 8));
  }

  public static void main(String[] args) {
    run();
  }
}
