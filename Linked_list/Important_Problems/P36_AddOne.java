package Linked_list.Important_Problems;

/** Add 1 to a number represented by digits. O(n): reverse, add carry, then reverse again. */
public class P36_AddOne {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node reverse(Node h) {
    Node p = null,
      c = h;
    while (c != null) {
      Node n = c.next;
      c.next = p;
      p = c;
      c = n;
    }
    return p;
  }

  static Node addOne(Node h) {
    h = reverse(h);
    Node t = h;
    int carry = 1;
    while (t != null && carry != 0) {
      int x = t.data + carry;
      t.data = x % 10;
      carry = x / 10;
      if (t.next == null && carry != 0) {
        t.next = new Node(carry);
        carry = 0;
      }
      t = t.next;
    }
    h = reverse(h);
    return h;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(9);
    h.next.next = new Node(9);
    h = addOne(h);
    for (Node t = h; t != null; t = t.next) System.out.print(t.data);
  }
}
