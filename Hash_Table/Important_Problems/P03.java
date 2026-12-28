package Hash_Table.Important_Problems;

/**
 * 3. Two Sum
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P03 {

  static int[] twoSum(int[] a, int t) {
    java.util.Map<Integer, Integer> m = new java.util.HashMap<>();
    for (int i = 0; i < a.length; i++) {
      if (m.containsKey(t - a[i])) return new int[] { m.get(t - a[i]), i };
      m.put(a[i], i);
    }
    return new int[] {};
  }

  static void run() {
    System.out.println(
      java.util.Arrays.toString(twoSum(new int[] { 2, 7, 11, 15 }, 9))
    );
  }

  public static void main(String[] args) {
    run();
  }
}
