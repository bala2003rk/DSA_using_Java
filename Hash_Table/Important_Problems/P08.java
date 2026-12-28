package Hash_Table.Important_Problems;

import java.util.HashMap;
import java.util.Map;

/**
 * 8. Longest Substring Without Repeat
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P08 {

  static int length(String s) {
    Map<Character, Integer> m = new HashMap<>();
    int b = 0;
    for (int i = 0, j = 0; j < s.length(); j++) {
      char c = s.charAt(j);
      if (m.containsKey(c)) i = Math.max(i, m.get(c) + 1);
      m.put(c, j);
      b = Math.max(b, j - i + 1);
    }
    return b;
  }

  static void run() {
    System.out.println(length("abcabcbb"));
  }

  public static void main(String[] args) {
    run();
  }
}
