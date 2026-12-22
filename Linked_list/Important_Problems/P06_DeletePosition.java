package Linked_list.Important_Problems;

/** Delete at position. O(n): unlink the target after validating the position. */
public class P06_DeletePosition {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node head;

  static void delete(int pos) {
    if (head == null || pos < 0) return;
    if (pos == 0) {
      head = head.next;
      return;
    }
    Node t = head;
    for (int i = 0; i < pos - 1 && t != null; i++) t = t.next;
    if (t == null || t.next == null) return;
    t.next = t.next.next;
  }

  static void print() {
    for (Node t = head; t != null; t = t.next) System.out.print(t.data + " ");
  }

  public static void main(String[] args) {
    head = new Node(1);
    head.next = new Node(2);
    head.next.next = new Node(3);
    delete(1);
    print();
  }
}
