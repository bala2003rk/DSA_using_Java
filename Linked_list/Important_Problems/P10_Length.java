package Linked_list.Important_Problems;

/** Length. O(n): count nodes until null. */
public class P10_Length {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static int length(Node head) {
    int n = 0;
    for (Node t = head; t != null; t = t.next) n++;
    return n;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    System.out.println(length(h));
  }
}
