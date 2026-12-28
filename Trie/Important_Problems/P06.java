package Trie.Important_Problems;


/**
 * 6. Longest Common Prefix
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P06 {

  static String longestCommonPrefix(String[] a) {
    if (a.length == 0) return "";
    String p = a[0];
    for (int i = 1; i < a.length; i++) {
      while (!a[i].startsWith(p)) p = p.substring(0, p.length() - 1);
    }
    return p;
  }

  static void run() {
    System.out.println(
      longestCommonPrefix(new String[] { "flower", "flow", "flight" })
    );
  }

  public static void main(String[] args) {
    run();
  }
}
