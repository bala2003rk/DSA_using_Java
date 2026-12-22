package Linked_list.Important_Problems;

/** Add two numbers stored as linked-list digits. O(n+m): process nodes and carry together. */
public class P37_AddTwoNumbers {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node add(Node a, Node b) {
    Node d = new Node(0),
      t = d;
    int carry = 0;
    while (a != null || b != null || carry != 0) {
      int sum = carry + (a == null ? 0 : a.data) + (b == null ? 0 : b.data);
      carry = sum / 10;
      t.next = new Node(sum % 10);
      t = t.next;
      if (a != null) a = a.next;
      if (b != null) b = b.next;
    }
    return d.next;
  }

  public static void main(String[] args) {
    Node a = new Node(2);
    a.next = new Node(4);
    a.next.next = new Node(3);
    Node b = new Node(5);
    b.next = new Node(6);
    b.next.next = new Node(4);
    for (Node t = add(a, b); t != null; t = t.next) System.out.print(
      t.data + " "
    );
  }
}
