package Hash_Table.Important_Problems;

import java.util.HashSet;
import java.util.Set;

/**
 * 7. Longest Consecutive Sequence
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P07 {

  static int longest(int[] a) {
    Set<Integer> s = new HashSet<>();
    for (int x : a) s.add(x);
    int b = 0;
    for (int x : s) {
      if (!s.contains(x - 1)) {
        int c = 1;
        while (s.contains(x + c)) c++;
        b = Math.max(b, c);
      }
    }
    return b;
  }

  static void run() {
    System.out.println(longest(new int[] { 100, 4, 200, 1, 3, 2 }));
  }

  public static void main(String[] args) {
    run();
  }
}
