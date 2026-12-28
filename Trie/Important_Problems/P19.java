package Trie.Important_Problems;

/**
 * 19. Word break
 *
 * Interview focus: understand invariants, edge cases, and complexity.
 * Approach: apply the operations and invariants of Trie.
 */
public class P19 {
  public static void main(String[] args) {
    java.util.Map<Character,java.util.Set<String>> t = new java.util.HashMap<>(); t.put('c', new java.util.HashSet<>(java.util.Arrays.asList("car","cat"))); System.out.println(t.get('c'));
  }
}
