package Tree.Implementation;

import java.util.ArrayList;
import java.util.List;

/** AVL tree with insert/delete and balance rotations. */
public class AVLTree {
  private static class Node {
    int value, height = 1;
    Node left, right;
    Node(int value) { this.value = value; }
  }

  private Node root;
  private int size;

  public void insert(int value) {
    if (contains(value)) return;
    root = insert(root, value);
    size++;
  }

  private Node insert(Node node, int value) {
    if (node == null) return new Node(value);
    if (value < node.value) node.left = insert(node.left, value);
    else node.right = insert(node.right, value);
    return rebalance(node);
  }

  public void delete(int value) {
    if (!contains(value)) return;
    root = delete(root, value);
    size--;
  }

  private Node delete(Node node, int value) {
    if (node == null) return null;
    if (value < node.value) node.left = delete(node.left, value);
    else if (value > node.value) node.right = delete(node.right, value);
    else {
      if (node.left == null || node.right == null) return node.left != null ? node.left : node.right;
      Node successor = node.right;
      while (successor.left != null) successor = successor.left;
      node.value = successor.value;
      node.right = delete(node.right, successor.value);
    }
    return rebalance(node);
  }

  public boolean contains(int value) { return contains(root, value); }
  private boolean contains(Node node, int value) {
    while (node != null) {
      if (value == node.value) return true;
      node = value < node.value ? node.left : node.right;
    }
    return false;
  }

  public int size() { return size; }
  public int height() { return root == null ? -1 : root.height - 1; }
  public boolean isBalanced() { return isBalanced(root); }
  private boolean isBalanced(Node node) { return node == null || Math.abs(balance(node)) <= 1 && isBalanced(node.left) && isBalanced(node.right); }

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

  private Node rebalance(Node node) {
    update(node);
    int balance = balance(node);
    if (balance > 1 && balance(node.left) >= 0) return rotateRight(node);
    if (balance > 1) { node.left = rotateLeft(node.left); return rotateRight(node); }
    if (balance < -1 && balance(node.right) <= 0) return rotateLeft(node);
    if (balance < -1) { node.right = rotateRight(node.right); return rotateLeft(node); }
    return node;
  }

  private Node rotateRight(Node node) {
    Node newRoot = node.left;
    node.left = newRoot.right;
    newRoot.right = node;
    update(node);
    update(newRoot);
    return newRoot;
  }

  private Node rotateLeft(Node node) {
    Node newRoot = node.right;
    node.right = newRoot.left;
    newRoot.left = node;
    update(node);
    update(newRoot);
    return newRoot;
  }

  private int balance(Node node) { return node == null ? 0 : height(node.left) - height(node.right); }
  private int height(Node node) { return node == null ? 0 : node.height; }
  private void update(Node node) { node.height = 1 + Math.max(height(node.left), height(node.right)); }

  public static void main(String[] args) {
    AVLTree tree = new AVLTree();
    for (int value : new int[]{10,20,30,40,50,25}) tree.insert(value);
    System.out.println(tree.inorder());
    System.out.println("Balanced=" + tree.isBalanced() + ", height=" + tree.height());
  }
}
