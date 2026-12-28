package Queue.Important_Problems;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/**
 * 12. Generate Binary Numbers
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P12 {

  static List<String> binary(int n) {
    ArrayDeque<String> q = new ArrayDeque<>();
    List<String> r = new ArrayList<>();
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
