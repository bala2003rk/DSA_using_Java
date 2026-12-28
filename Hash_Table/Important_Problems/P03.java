package Hash_Table.Important_Problems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * 3. Two Sum
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P03 {

  static int[] twoSum(int[] a, int t) {
    Map<Integer, Integer> m = new HashMap<>();
    for (int i = 0; i < a.length; i++) {
      if (m.containsKey(t - a[i])) return new int[] { m.get(t - a[i]), i };
      m.put(a[i], i);
    }
    return new int[] {};
  }

  static void run() {
    System.out.println(
      Arrays.toString(twoSum(new int[] { 2, 7, 11, 15 }, 9))
    );
  }

  public static void main(String[] args) {
    run();
  }
}
