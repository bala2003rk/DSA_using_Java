package Linked_list.Important_Problems;

/** Split into halves. O(n): slow/fast pointers detach the second half. */
public class P30_SplitHalves {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node[] split(Node h) {
    if (h == null) return new Node[] { null, null };
    Node s = h,
      f = h;
    while (f.next != null && f.next.next != null) {
      s = s.next;
      f = f.next.next;
    }
    Node b = s.next;
    s.next = null;
    return new Node[] { h, b };
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    h.next.next.next = new Node(4);
    Node[] p = split(h);
    System.out.println(p[0].data + " " + p[1].data);
  }
}
