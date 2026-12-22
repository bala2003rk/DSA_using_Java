package Linked_list.Important_Problems;

/** Linked-list quick sort sketch. O(n log n) average: partition values around a pivot and recursively sort halves. */
public class P34_QuickSort {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node[] partition(Node h) {
    if (h == null) return new Node[] { null, null };
    Node d = new Node(0),
      g = new Node(0),
      dt = d,
      gt = g,
      p = h,
      h1 = h.next;
    h.next = null;
    for (Node t = h1; t != null; ) {
      Node n = t.next;
      t.next = null;
      if (t.data < p.data) {
        dt.next = t;
        dt = t;
      } else {
        gt.next = t;
        gt = t;
      }
      t = n;
    }
    return new Node[] { d.next, p, g.next };
  }

  static Node concat(Node a, Node b) {
    if (a == null) return b;
    Node t = a;
    while (t.next != null) t = t.next;
    t.next = b;
    return a;
  }

  static Node sort(Node h) {
    if (h == null || h.next == null) return h;
    Node[] z = partition(h);
    Node l = z[0],
      p = z[1],
      r = z[2];
    p.next = sort(r);
    return concat(sort(l), p);
  }

  public static void main(String[] args) {
    Node h = new Node(3);
    h.next = new Node(1);
    h.next.next = new Node(4);
    h.next.next.next = new Node(2);
    for (Node t = sort(h); t != null; t = t.next) System.out.print(
      t.data + " "
    );
  }
}
