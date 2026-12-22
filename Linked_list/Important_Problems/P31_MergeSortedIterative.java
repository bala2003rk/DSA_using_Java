package Linked_list.Important_Problems;

/** Merge sorted lists iteratively. O(n+m): choose the smaller node each step. */
public class P31_MergeSortedIterative {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node merge(Node a, Node b) {
    Node d = new Node(0),
      t = d;
    while (a != null && b != null) {
      if (a.data < b.data) {
        t.next = a;
        a = a.next;
      } else {
        t.next = b;
        b = b.next;
      }
      t = t.next;
    }
    t.next = a != null ? a : b;
    return d.next;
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
