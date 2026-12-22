package Linked_list.Important_Problems;

/** Merge sorted lists recursively. O(n+m), O(n+m) stack: attach the smaller head to recursive merge. */
public class P32_MergeSortedRecursive {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node merge(Node a, Node b) {
    if (a == null) return b;
    if (b == null) return a;
    if (a.data < b.data) {
      a.next = merge(a.next, b);
      return a;
    }
    b.next = merge(a, b.next);
    return b;
  }

  public static void main(String[] args) {
    Node a = new Node(1);
    a.next = new Node(3);
    Node b = new Node(2);
    b.next = new Node(4);
    for (Node t = merge(a, b); t != null; t = t.next) System.out.print(
      t.data + " "
    );
  }
}
