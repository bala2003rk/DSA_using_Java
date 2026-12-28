package Stack.Important_Problems;

import java.util.ArrayDeque;

/**
 * 8. Largest Rectangle in Histogram
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P08 {

  static int largestRectangle(int[] h) {
    ArrayDeque<Integer> s = new ArrayDeque<>();
    int ans = 0,
      i = 0;
    while (i <= h.length) {
      int cur = i == h.length ? 0 : h[i];
      while (!s.isEmpty() && cur < h[s.peek()]) {
        int height = h[s.pop()];
        int left = s.isEmpty() ? 0 : s.peek() + 1;
        ans = Math.max(ans, height * (i - left));
      }
      s.push(i++);
    }
    return ans;
  }

  static void run() {
    System.out.println(largestRectangle(new int[] { 2, 1, 5, 6, 2, 3 }));
  }

  public static void main(String[] args) {
    run();
  }
}
