package Tree.Important_Problems;


/**
 * 13. Diameter
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P13 {

  static class N {

    int v;
    N l, r;

    N(int v) {
      this.v = v;
    }
  }

  static int diameter(N n) {
    int[] d = { 0 };
    h(n, d);
    return d[0];
  }

  static int h(N n, int[] d) {
    if (n == null) return 0;
    int l = h(n.l, d),
      rr = h(n.r, d);
    d[0] = Math.max(d[0], l + rr);
    return 1 + Math.max(l, rr);
  }

  static void run() {
    N r = new N(1);
    r.l = new N(2);
    r.r = new N(3);
    r.l.l = new N(4);
    r.l.r = new N(5);
    System.out.println(diameter(r));
  }

  public static void main(String[] args) {
    run();
  }
}
