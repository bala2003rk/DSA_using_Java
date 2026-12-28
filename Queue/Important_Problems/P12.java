package Queue.Important_Problems;

/**
 * 12. Generate Binary Numbers
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P12 {

  static java.util.List<String> binary(int n) {
    java.util.ArrayDeque<String> q = new java.util.ArrayDeque<>();
    java.util.List<String> r = new java.util.ArrayList<>();
    q.offer("1");
    for (int i = 0; i < n; i++) {
      String s = q.poll();
      r.add(s);
      q.offer(s + "0");
      q.offer(s + "1");
    }
    return r;
  }

  static void run() {
    System.out.println(binary(5));
  }

  public static void main(String[] args) {
    run();
  }
}
