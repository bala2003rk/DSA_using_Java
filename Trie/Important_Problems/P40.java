package Trie.Important_Problems;

/**
 * 40. Compressed trie
 *
 * Interview focus: understand invariants, edge cases, and complexity.
 * Approach: apply the operations and invariants of Trie.
 */
public class P40 {
  public static void main(String[] args) {
    java.util.Map<Character,java.util.Set<String>> t = new java.util.HashMap<>(); t.put('c', new java.util.HashSet<>(java.util.Arrays.asList("car","cat"))); System.out.println(t.get('c'));
  }
}
