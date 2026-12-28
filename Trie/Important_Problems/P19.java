package Trie.Important_Problems;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * 19. Word Break
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P19 {

  static boolean wordBreak(String s, Set<String> d) {
    boolean[] b = new boolean[s.length() + 1];
    b[0] = true;
    for (int i = 1; i <= s.length(); i++) for (int j = 0; j < i; j++) if (
      b[j] && d.contains(s.substring(j, i))
    ) {
      b[i] = true;
      break;
    }
    return b[s.length()];
  }

  static void run() {
    System.out.println(
      wordBreak(
        "leetcode",
        new HashSet<>(Arrays.asList("leet", "code"))
      )
    );
  }

  public static void main(String[] args) {
    run();
  }
}
