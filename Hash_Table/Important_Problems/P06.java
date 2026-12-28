package Hash_Table.Important_Problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 6. Group Anagrams
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P06 {

  static List<List<String>> group(String[] a) {
    Map<String, List<String>> m = new HashMap<>();
    for (String s : a) {
      char[] c = s.toCharArray();
      Arrays.sort(c);
      m.computeIfAbsent(new String(c), k -> new ArrayList<>()).add(s);
    }
    return new ArrayList<>(m.values());
  }

  static void run() {
    System.out.println(
      group(new String[] { "eat", "tea", "tan", "ate", "nat", "bat" })
    );
  }

  public static void main(String[] args) {
    run();
  }
}
