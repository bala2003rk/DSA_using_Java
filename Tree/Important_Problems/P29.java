package Tree.Important_Problems;


/**
 * 29. Kth Smallest
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P29 {

  static class N {

    int v;
    N l, r;

    N(int v) {
      this.v = v;
    }
  }

  static int kth(N n, int[] k) {
    if (n == null) return -1;
    int l = kth(n.l, k);
    if (l != -1) return l;
    if (--k[0] == 0) return n.v;
    return kth(n.r, k);
  }

  static void run() {
    N r = new N(5);
    r.l = new N(3);
    r.r = new N(7);
    r.l.l = new N(2);
    r.l.r = new N(4);
    System.out.println(kth(r, new int[] { 3 }));
  }

  public static void main(String[] args) {
    run();
  }
}
