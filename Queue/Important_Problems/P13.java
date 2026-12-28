package Queue.Important_Problems;

import java.util.ArrayDeque;
import java.util.Arrays;

/**
 * 13. Sliding Window Maximum
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P13 {

  static int[] slidingMax(int[] a, int k) {
    int[] r = new int[a.length - k + 1];
    ArrayDeque<Integer> d = new ArrayDeque<>();
    for (int i = 0; i < a.length; i++) {
      while (!d.isEmpty() && d.peekFirst() < i - k + 1) d.pollFirst();
      while (!d.isEmpty() && a[d.peekLast()] <= a[i]) d.pollLast();
      d.offerLast(i);
      if (i >= k - 1) r[i - k + 1] = a[d.peekFirst()];
    }
    return r;
  }

  static void run() {
    System.out.println(
      Arrays.toString(
        slidingMax(new int[] { 1, 3, -1, -3, 5, 3, 6, 7 }, 3)
      )
    );
  }

  public static void main(String[] args) {
    run();
  }
}
