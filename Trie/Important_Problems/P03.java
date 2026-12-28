package Trie.Important_Problems;


/**
 * 3. Starts With
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P03 {

  static class T {

    T[] c = new T[26];
  }

  static T r = new T();

  static void insert(String s) {
    T n = r;
    for (char c : s.toCharArray()) {
      int i = c - 'a';
      if (n.c[i] == null) n.c[i] = new T();
      n = n.c[i];
    }
  }

  static boolean prefix(String s) {
    T n = r;
    for (char c : s.toCharArray()) {
      n = n.c[c - 'a'];
      if (n == null) return false;
    }
    return true;
  }

  static void run() {
    insert("cat");
    insert("car");
    System.out.println(prefix("ca"));
  }

  public static void main(String[] args) {
    run();
  }
}
