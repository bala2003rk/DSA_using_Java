package Linked_list.Important_Problems;

/** Update node at position. O(n): locate the node and replace its value. */
public class P09_UpdateNode {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static boolean update(Node head, int pos, int value) {
    if (pos < 0) return false;
    Node t = head;
    for (int i = 0; i < pos && t != null; i++) t = t.next;
    if (t == null) return false;
    t.data = value;
    return true;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    update(h, 1, 20);
    System.out.print(h.data + " " + h.next.data + " " + h.next.next.data);
  }
}
