package Hash_Table.Important_Problems;

/**
 * 5. Contains Duplicate
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P05 {

  static boolean duplicate(int[] a) {
    java.util.Set<Integer> s = new java.util.HashSet<>();
    for (int x : a) if (!s.add(x)) return true;
    return false;
  }

  static void run() {
    System.out.println(duplicate(new int[] { 1, 2, 3, 1 }));
  }

  public static void main(String[] args) {
    run();
  }
}
