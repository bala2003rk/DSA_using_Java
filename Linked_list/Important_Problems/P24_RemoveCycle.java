package Linked_list.Important_Problems;

/** Remove cycle. O(n): find cycle start, then walk to the node before its entry. */
public class P24_RemoveCycle {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static void removeCycle(Node h) {
    Node s = h,
      f = h;
    while (f != null && f.next != null) {
      s = s.next;
      f = f.next.next;
      if (s == f) {
        s = h;
        while (s != f) {
          s = s.next;
          f = f.next;
        }
        Node p = s;
        while (p.next != s) p = p.next;
        p.next = null;
        return;
      }
    }
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    h.next.next.next = h.next;
    removeCycle(h);
    System.out.println(h.next.next.next == null);
  }
}
