package Trie.Implementation;

import java.util.ArrayList;
import java.util.List;

/** Lowercase standard trie with counts, deletion, and prefix autocomplete. */
public class Trie {
  private static class Node {
    final Node[] children = new Node[26];
    int words;
    int prefixes;
  }

  private final Node root = new Node();
  private int size;

  public void insert(String word) {
    validate(word);
    Node node = root;
    node.prefixes++;
    for (char character : word.toCharArray()) {
      int index = character - 'a';
      if (node.children[index] == null) node.children[index] = new Node();
      node = node.children[index];
      node.prefixes++;
    }
    node.words++;
    size++;
  }

  public boolean search(String word) {
    Node node = findNode(word);
    return node != null && node.words > 0;
  }

  public boolean startsWith(String prefix) {
    Node node = findNode(prefix);
    return node != null && node.prefixes > 0;
  }

  public int countWordsEqualTo(String word) {
    Node node = findNode(word);
    return node == null ? 0 : node.words;
  }

  public int countWordsStartingWith(String prefix) {
    Node node = findNode(prefix);
    return node == null ? 0 : node.prefixes;
  }

  public boolean delete(String word) {
    if (!search(word)) return false;
    Node node = root;
    node.prefixes--;
    for (char character : word.toCharArray()) {
      int index = character - 'a';
      node = node.children[index];
      node.prefixes--;
    }
    node.words--;
    size--;
    prune(root, word, 0);
    return true;
  }

  private boolean prune(Node node, String word, int depth) {
    if (depth == word.length()) return node.prefixes == 0;
    int index = word.charAt(depth) - 'a';
    if (node.children[index] != null && prune(node.children[index], word, depth + 1)) {
      node.children[index] = null;
    }
    return node.prefixes == 0;
  }

  public List<String> wordsWithPrefix(String prefix) {
    validate(prefix);
    List<String> words = new ArrayList<>();
    Node node = findNode(prefix);
    if (node == null) return words;
    collect(node, new StringBuilder(prefix), words);
    return words;
  }

  private void collect(Node node, StringBuilder word, List<String> words) {
    if (node.words > 0) words.add(word.toString());
    for (int i = 0; i < 26; i++) {
      if (node.children[i] != null) {
        word.append((char) ('a' + i));
        collect(node.children[i], word, words);
        word.setLength(word.length() - 1);
      }
    }
  }

  public int size() { return size; }
  public boolean isEmpty() { return size == 0; }

  private Node findNode(String text) {
    validate(text);
    Node node = root;
    for (char character : text.toCharArray()) {
      node = node.children[character - 'a'];
      if (node == null) return null;
    }
    return node;
  }

  private void validate(String text) {
    if (text == null || text.isEmpty()) throw new IllegalArgumentException("Text cannot be null or empty");
    for (char character : text.toCharArray()) {
      if (character < 'a' || character > 'z') throw new IllegalArgumentException("Only lowercase letters are supported");
    }
  }

  public static void main(String[] args) {
    Trie trie = new Trie();
    trie.insert("car"); trie.insert("cat"); trie.insert("cart");
    System.out.println(trie.wordsWithPrefix("car"));
    System.out.println(trie.countWordsStartingWith("ca"));
    trie.delete("car");
    System.out.println(trie.search("car"));
  }
}
