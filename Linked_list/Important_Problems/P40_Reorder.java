package Linked_list.Important_Problems;

/** Reorder first-last-second-second-last. O(n): find middle, reverse second half, interleave. */
public class P40_Reorder {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node reverse(Node h) {
    Node p = null;
    while (h != null) {
      Node n = h.next;
      h.next = p;
      p = h;
      h = n;
    }
    return p;
  }

  static void reorder(Node h) {
    if (h == null || h.next == null) return;
    Node s = h,
      f = h;
    while (f.next != null && f.next.next != null) {
      s = s.next;
      f = f.next.next;
    }
    Node b = reverse(s.next);
    s.next = null;
    while (b != null) {
      Node a = h.next,
        c = b.next;
      h.next = b;
      b.next = a;
      h = a;
      b = c;
    }
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    h.next.next.next = new Node(4);
    reorder(h);
    for (Node t = h; t != null; t = t.next) System.out.print(t.data + " ");
  }
}
