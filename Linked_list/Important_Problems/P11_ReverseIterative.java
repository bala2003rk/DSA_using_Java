package Linked_list.Important_Problems;

/** Reverse iteratively. O(n), O(1): redirect next pointers using previous/current. */
public class P11_ReverseIterative {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node reverse(Node h) {
    Node prev = null,
      c = h;
    while (c != null) {
      Node n = c.next;
      c.next = prev;
      prev = c;
      c = n;
    }
    return prev;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    for (Node t = reverse(h); t != null; t = t.next) System.out.print(
      t.data + " "
    );
  }
}
