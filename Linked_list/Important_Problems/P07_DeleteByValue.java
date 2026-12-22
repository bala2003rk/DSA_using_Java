package Linked_list.Important_Problems;

/** Delete first occurrence of value. O(n): dummy node simplifies deletion from head. */
public class P07_DeleteByValue {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node head;

  static void delete(int value) {
    Node dummy = new Node(0);
    dummy.next = head;
    Node t = dummy;
    while (t.next != null && t.next.data != value) t = t.next;
    if (t.next != null) t.next = t.next.next;
    head = dummy.next;
  }

  static void print() {
    for (Node t = head; t != null; t = t.next) System.out.print(t.data + " ");
  }

  public static void main(String[] args) {
    head = new Node(1);
    head.next = new Node(2);
    head.next.next = new Node(3);
    delete(2);
    print();
  }
}
