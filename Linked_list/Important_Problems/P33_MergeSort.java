package Linked_list.Important_Problems;

/** Sort using merge sort. O(n log n): split at middle and merge sorted halves. */
public class P33_MergeSort {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node middle(Node h) {
    Node s = h,
      f = h.next;
    while (f != null) {
      f = f.next;
      if (f != null) {
        s = s.next;
        f = f.next;
      }
    }
    return s;
  }

  static Node merge(Node a, Node b) {
    Node d = new Node(0),
      t = d;
    while (a != null && b != null) {
      if (a.data < b.data) {
        t.next = a;
        a = a.next;
      } else {
        t.next = b;
        b = b.next;
      }
      t = t.next;
    }
    t.next = a != null ? a : b;
    return d.next;
  }

  static Node sort(Node h) {
    if (h == null || h.next == null) return h;
    Node m = middle(h),
      b = m.next;
    m.next = null;
    return merge(sort(h), sort(b));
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
