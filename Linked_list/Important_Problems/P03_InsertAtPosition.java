package Linked_list.Important_Problems;

/** Insert at position. O(n): positions are 0-based; position 0 is handled specially. */
public class P03_InsertAtPosition {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node head;

  static void insert(int pos, int data) {
    if (pos < 0) return;
    Node n = new Node(data);
    if (pos == 0) {
      n.next = head;
      head = n;
      return;
    }
    Node t = head;
    for (int i = 0; i < pos - 1 && t != null; i++) t = t.next;
    if (t == null) return;
    n.next = t.next;
    t.next = n;
  }

  static void print() {
    for (Node t = head; t != null; t = t.next) System.out.print(t.data + " ");
  }

  public static void main(String[] args) {
    head = new Node(1);
    head.next = new Node(3);
    insert(1, 2);
    print();
  }
}
