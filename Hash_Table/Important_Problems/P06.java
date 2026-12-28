package Hash_Table.Important_Problems;

/**
 * 6. Group Anagrams
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P06 {

  static java.util.List<java.util.List<String>> group(String[] a) {
    java.util.Map<String, java.util.List<String>> m = new java.util.HashMap<>();
    for (String s : a) {
      char[] c = s.toCharArray();
      java.util.Arrays.sort(c);
      m.computeIfAbsent(new String(c), k -> new java.util.ArrayList<>()).add(s);
    }
    return new java.util.ArrayList<>(m.values());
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
