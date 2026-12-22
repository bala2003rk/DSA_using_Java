package Linked_list.Important_Problems;

/** Insert into sorted circular list. O(n): handle empty, before head, and wrap-around cases. */
public class P47_InsertSortedCircular {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node insert(Node h, int x) {
    Node n = new Node(x);
    if (h == null) {
      n.next = n;
      return n;
    }
    Node p = h,
      c = h.next;
    if (x < h.data) {
      n.next = h;
      p = h;
      while (p.next != h) p = p.next;
      p.next = n;
      return n;
    }
    do {
      if (p.data <= x && x <= c.data) {
        n.next = c;
        p.next = n;
        return h;
      }
      p = c;
      c = c.next;
    } while (p != h);
    n.next = h;
    p.next = n;
    return h;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(3);
    h.next.next = h;
    h = insert(h, 2);
    System.out.println(h.next.data);
  }
}
