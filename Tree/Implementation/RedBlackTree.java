package Tree.Implementation;

import java.util.ArrayList;
import java.util.List;

/** Left-leaning red-black tree insert/search implementation. */
public class RedBlackTree {
  private static final boolean RED = true;
  private static final boolean BLACK = false;

  private static class Node {
    int value;
    Node left, right;
    boolean color;
    Node(int value, boolean color) { this.value = value; this.color = color; }
  }

  private Node root;
  private int size;

  public void insert(int value) {
    if (contains(value)) return;
    root = insert(root, value);
    root.color = BLACK;
    size++;
  }

  private Node insert(Node node, int value) {
    if (node == null) return new Node(value, RED);
    if (value < node.value) node.left = insert(node.left, value);
    else node.right = insert(node.right, value);

    if (isRed(node.right) && !isRed(node.left)) node = rotateLeft(node);
    if (isRed(node.left) && isRed(node.left.left)) node = rotateRight(node);
    if (isRed(node.left) && isRed(node.right)) flipColors(node);
    return node;
  }

  public boolean contains(int value) {
    Node node = root;
    while (node != null) {
      if (value == node.value) return true;
      node = value < node.value ? node.left : node.right;
    }
    return false;
  }

  public int size() { return size; }
  public boolean isEmpty() { return root == null; }
  public int height() { return height(root); }
  private int height(Node node) { return node == null ? -1 : 1 + Math.max(height(node.left), height(node.right)); }

  public List<Integer> inorder() {
    List<Integer> values = new ArrayList<>();
    inorder(root, values);
    return values;
  }
  private void inorder(Node node, List<Integer> values) {
    if (node == null) return;
    inorder(node.left, values);
    values.add(node.value);
    inorder(node.right, values);
  }

  public boolean isValidRedBlack() {
    if (root == null) return true;
    if (isRed(root)) return false;
    int blackHeight = -1;
    return valid(root, 0, blackHeight);
  }

  private boolean valid(Node node, int height, int target) {
    if (node == null) {
      return target == -1 || height == target;
    }
    if (isRed(node) && (isRed(node.left) || isRed(node.right))) return false;
    int next = height + (isRed(node) ? 0 : 1);
    if (node.left == null && node.right == null) {
      return target == -1 || next == target;
    }
    return valid(node.left, next, target) && valid(node.right, next, target);
  }

  private boolean isRed(Node node) { return node != null && node.color == RED; }

  private Node rotateLeft(Node node) {
    Node newRoot = node.right;
    node.right = newRoot.left;
    newRoot.left = node;
    newRoot.color = node.color;
    node.color = RED;
    return newRoot;
  }

  private Node rotateRight(Node node) {
    Node newRoot = node.left;
    node.left = newRoot.right;
    newRoot.right = node;
    newRoot.color = node.color;
    node.color = RED;
    return newRoot;
  }

  private void flipColors(Node node) {
    node.color = RED;
    node.left.color = BLACK;
    node.right.color = BLACK;
  }

  public static void main(String[] args) {
    RedBlackTree tree = new RedBlackTree();
    for (int value : new int[]{10,20,30,15,25,5,1}) tree.insert(value);
    System.out.println(tree.inorder());
  }
}
