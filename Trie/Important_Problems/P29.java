package Trie.Important_Problems;

/**
 * 29. Most common
 *
 * Interview focus: understand invariants, edge cases, and complexity.
 * Approach: apply the operations and invariants of Trie.
 */
public class P29 {
  public static void main(String[] args) {
    java.util.Map<Character,java.util.Set<String>> t = new java.util.HashMap<>(); t.put('c', new java.util.HashSet<>(java.util.Arrays.asList("car","cat"))); System.out.println(t.get('c'));
  }
}
