package Tree.Implementation;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/** Binary search tree with recursive and iterative core operations. */
public class BinarySearchTree {
  private static class Node {
    int value;
    Node left;
    Node right;
    Node(int value) { this.value = value; }
  }

  private Node root;
  private int size;

  public void insert(int value) {
    if (search(value)) return;
    root = insert(root, value);
    size++;
  }

  private Node insert(Node node, int value) {
    if (node == null) return new Node(value);
    if (value < node.value) node.left = insert(node.left, value);
    else if (value > node.value) node.right = insert(node.right, value);
    return node;
  }

  public boolean search(int value) {
    Node node = root;
    while (node != null) {
      if (value == node.value) return true;
      node = value < node.value ? node.left : node.right;
    }
    return false;
  }

  public void delete(int value) {
    if (!search(value)) return;
    root = delete(root, value);
    size--;
  }

  private Node delete(Node node, int value) {
    if (node == null) return null;
    if (value < node.value) node.left = delete(node.left, value);
    else if (value > node.value) node.right = delete(node.right, value);
    else {
      if (node.left == null) return node.right;
      if (node.right == null) return node.left;
      Node successor = minimumNode(node.right);
      node.value = successor.value;
      node.right = delete(node.right, successor.value);
    }
    return node;
  }

  public int minimum() {
    ensureNotEmpty();
    return minimumNode(root).value;
  }

  public int maximum() {
    ensureNotEmpty();
    Node node = root;
    while (node.right != null) node = node.right;
    return node.value;
  }

  private Node minimumNode(Node node) {
    while (node.left != null) node = node.left;
    return node;
  }

  public Integer floor(int value) {
    Integer result = null;
    Node node = root;
    while (node != null) {
      if (node.value == value) return node.value;
      if (node.value < value) { result = node.value; node = node.right; }
      else node = node.left;
    }
    return result;
  }

  public Integer ceil(int value) {
    Integer result = null;
    Node node = root;
    while (node != null) {
      if (node.value == value) return node.value;
      if (node.value > value) { result = node.value; node = node.left; }
      else node = node.right;
    }
    return result;
  }

  public int size() { return size; }
  public boolean isEmpty() { return root == null; }
  public int height() { return height(root); }
  private int height(Node node) { return node == null ? -1 : 1 + Math.max(height(node.left), height(node.right)); }

  public void clear() { root = null; size = 0; }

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

  public List<Integer> preorder() {
    List<Integer> values = new ArrayList<>();
    preorder(root, values);
    return values;
  }
  private void preorder(Node node, List<Integer> values) {
    if (node == null) return;
    values.add(node.value);
    preorder(node.left, values);
    preorder(node.right, values);
  }

  public List<Integer> postorder() {
    List<Integer> values = new ArrayList<>();
    postorder(root, values);
    return values;
  }
  private void postorder(Node node, List<Integer> values) {
    if (node == null) return;
    postorder(node.left, values);
    postorder(node.right, values);
    values.add(node.value);
  }

  public List<Integer> levelOrder() {
    List<Integer> values = new ArrayList<>();
    if (root == null) return values;
    ArrayDeque<Node> queue = new ArrayDeque<>();
    queue.offer(root);
    while (!queue.isEmpty()) {
      Node node = queue.poll();
      values.add(node.value);
      if (node.left != null) queue.offer(node.left);
      if (node.right != null) queue.offer(node.right);
    }
    return values;
  }

  public boolean isValidBST() { return isValid(root, null, null); }
  private boolean isValid(Node node, Integer low, Integer high) {
    if (node == null) return true;
    if (low != null && node.value <= low) return false;
    if (high != null && node.value >= high) return false;
    return isValid(node.left, low, node.value) && isValid(node.right, node.value, high);
  }

  public Integer lowestCommonAncestor(int a, int b) {
    if (!search(a) || !search(b)) return null;
    Node node = root;
    while (node != null) {
      if (a < node.value && b < node.value) node = node.left;
      else if (a > node.value && b > node.value) node = node.right;
      else return node.value;
    }
    return null;
  }

  public int kthSmallest(int k) {
    if (k <= 0 || k > size) throw new IllegalArgumentException("Invalid k");
    ArrayList<Integer> values = new ArrayList<>(inorder());
    return values.get(k - 1);
  }

  private void ensureNotEmpty() {
    if (isEmpty()) throw new java.util.NoSuchElementException("Tree is empty");
  }

  public static void main(String[] args) {
    BinarySearchTree tree = new BinarySearchTree();
    for (int value : new int[]{50,30,70,20,40,60,80}) tree.insert(value);
    System.out.println(tree.inorder());
    System.out.println("Height=" + tree.height() + ", valid=" + tree.isValidBST());
  }
}
