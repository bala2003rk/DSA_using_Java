package Linked_list.Important_Problems;

/** Insert at end. O(n): traverse to the last node, or insert directly if empty. */
public class P02_InsertAtEnd {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node head;

  static void insert(int data) {
    Node n = new Node(data);
    if (head == null) {
      head = n;
      return;
    }
    Node t = head;
    while (t.next != null) t = t.next;
    t.next = n;
  }

  static void print() {
    for (Node t = head; t != null; t = t.next) System.out.print(t.data + " ");
  }

  public static void main(String[] args) {
    insert(1);
    insert(2);
    insert(3);
    print();
  }
}
