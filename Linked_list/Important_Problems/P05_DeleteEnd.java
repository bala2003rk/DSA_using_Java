package Linked_list.Important_Problems;

/** Delete end. O(n): find the penultimate node and detach it. */
public class P05_DeleteEnd {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node head;

  static void delete() {
    if (head == null) return;
    if (head.next == null) {
      head = null;
      return;
    }
    Node t = head;
    while (t.next.next != null) t = t.next;
    t.next = null;
  }

  static void print() {
    for (Node t = head; t != null; t = t.next) System.out.print(t.data + " ");
  }

  public static void main(String[] args) {
    head = new Node(1);
    head.next = new Node(2);
    head.next.next = new Node(3);
    delete();
    print();
  }
}
