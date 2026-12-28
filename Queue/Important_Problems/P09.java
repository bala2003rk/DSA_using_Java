package Queue.Important_Problems;


/**
 * 9. First Non-Repeating Character
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P09 {

  static char firstUnique(String s) {
    int[] f = new int[256];
    for (char c : s.toCharArray()) f[c]++;
    for (char c : s.toCharArray()) if (f[c] == 1) return c;
    return '#';
  }

  static void run() {
    System.out.println(firstUnique("leetcode"));
  }

  public static void main(String[] args) {
    run();
  }
}
