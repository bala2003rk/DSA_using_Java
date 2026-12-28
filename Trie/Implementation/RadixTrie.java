package Trie.Implementation;

import java.util.ArrayList;
import java.util.List;

/** Compressed prefix trie (radix/patricia-style) for lowercase strings. */
public class RadixTrie {
  private static class Node {
    String part = "";
    boolean terminal;
    final java.util.Map<Character, Node> children = new java.util.HashMap<>();
  }

  private final Node root = new Node();

  public void insert(String word) {
    validate(word);
    insert(root, word);
  }

  private void insert(Node node, String word) {
    if (word.isEmpty()) {
      node.terminal = true;
      return;
    }
    Node child = node.children.get(word.charAt(0));
    if (child == null) {
      Node newNode = new Node();
      newNode.part = word;
      newNode.terminal = true;
      node.children.put(word.charAt(0), newNode);
      return;
    }
    int common = commonPrefix(child.part, word);
    if (common == child.part.length()) {
      insert(child, word.substring(common));
      return;
    }
    Node split = new Node();
    split.part = child.part.substring(0, common);
    node.children.put(split.part.charAt(0), split);
    split.children.put(child.part.charAt(common), child);
    child.part = child.part.substring(common);
    if (common < word.length()) {
      Node remainder = new Node();
      remainder.part = word.substring(common);
      remainder.terminal = true;
      split.children.put(remainder.part.charAt(0), remainder);
    } else {
      split.terminal = true;
    }
  }

  private int commonPrefix(String a, String b) {
    int length = Math.min(a.length(), b.length());
    int i = 0;
    while (i < length && a.charAt(i) == b.charAt(i)) i++;
    return i;
  }

  public boolean search(String word) {
    validate(word);
    return search(root, word);
  }

  private boolean search(Node node, String word) {
    if (word.isEmpty()) return node == root || node.terminal;
    Node child = node.children.get(word.charAt(0));
    if (child == null) return false;
    if (!word.startsWith(child.part)) return false;
    return search(child, word.substring(child.part.length()));
  }

  public boolean startsWith(String prefix) {
    validate(prefix);
    return startsWith(root, prefix);
  }

  private boolean startsWith(Node node, String text) {
    if (text.isEmpty()) return true;
    Node child = node.children.get(text.charAt(0));
    if (child == null) return false;
    int length = Math.min(child.part.length(), text.length());
    if (!child.part.substring(0, length).equals(text.substring(0, length))) return false;
    return text.length() <= child.part.length() || startsWith(child, text.substring(child.part.length()));
  }

  public List<String> keys() {
    List<String> result = new ArrayList<>();
    collect(root, "", result);
    return result;
  }

  private void collect(Node node, String prefix, List<String> result) {
    if (node.terminal) result.add(prefix);
    for (Node child : node.children.values()) collect(child, prefix + child.part, result);
  }

  private void validate(String word) {
    if (word == null || word.isEmpty()) throw new IllegalArgumentException("Text cannot be null or empty");
  }

  public static void main(String[] args) {
    RadixTrie trie = new RadixTrie();
    trie.insert("car"); trie.insert("cart"); trie.insert("cat");
    System.out.println(trie.keys());
  }
}
