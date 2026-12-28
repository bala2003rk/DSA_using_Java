package Trie.Important_Problems;


/**
 * 1. Implement Trie
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P01 {

  static class T {

    T[] c = new T[26];
    boolean end;
  }

  T r = new T();

  void insert(String s) {
    T n = r;
    for (char c : s.toCharArray()) {
      int i = c - 'a';
      if (n.c[i] == null) n.c[i] = new T();
      n = n.c[i];
    }
    n.end = true;
  }

  boolean search(String s) {
    T n = r;
    for (char c : s.toCharArray()) {
      n = n.c[c - 'a'];
      if (n == null) return false;
    }
    return n.end;
  }

  static void run() {
    T x = new T();
  }

  public static void main(String[] args) {
    run();
  }
}
