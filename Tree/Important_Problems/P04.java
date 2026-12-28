package Tree.Important_Problems;


/**
 * 4. Tree Traversals
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P04 {

  static class N {

    int v;
    N l, r;

    N(int v) {
      this.v = v;
    }
  }

  static void inorder(N n) {
    if (n == null) return;
    inorder(n.l);
    System.out.print(n.v + " ");
    inorder(n.r);
  }

  static void run() {
    N r = new N(2);
    r.l = new N(1);
    r.r = new N(3);
    inorder(r);
  }

  public static void main(String[] args) {
    run();
  }
}
