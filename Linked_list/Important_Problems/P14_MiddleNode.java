package Linked_list.Important_Problems;

/** Middle node. O(n): slow moves one node while fast moves two (upper-middle for even length). */
public class P14_MiddleNode {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node middle(Node h) {
    Node s = h,
      f = h;
    while (f != null && f.next != null) {
      s = s.next;
      f = f.next.next;
    }
    return s;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    h.next.next.next = new Node(4);
    System.out.println(middle(h).data);
  }
}
