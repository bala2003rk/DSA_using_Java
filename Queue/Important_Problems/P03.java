package Queue.Important_Problems;


/**
 * 3. Circular Queue
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P03 {

  static class CQ {

    int[] a;
    int f, r, c;

    CQ(int n) {
      a = new int[n];
      f = 0;
      r = -1;
      c = 0;
    }

    boolean offer(int x) {
      if (c == a.length) return false;
      r = (r + 1) % a.length;
      a[r] = x;
      c++;
      if (c == 1) f = r;
      return true;
    }

    Integer poll() {
      if (c == 0) return null;
      int x = a[f];
      f = (f + 1) % a.length;
      c--;
      return x;
    }
  }

  static void run() {
    CQ q = new CQ(3);
    q.offer(1);
    q.offer(2);
    System.out.println(q.poll());
  }

  public static void main(String[] args) {
    run();
  }
}
