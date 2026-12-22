package Linked_list.Important_Problems;

/** Split circular list into two halves. O(n): slow/fast find middle and make two circles. */
public class P46_SplitCircular {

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
    while (f.next != h && f.next.next != h) {
      s = s.next;
      f = f.next.next;
    }
    if (f.next.next == h) s = s.next;
    Node b = s.next;
    s.next = h;
    Node t = b;
    while (t.next != h) t = t.next;
    t.next = b;
    return new Node[] { h, b };
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    h.next.next.next = h;
    Node[] p = split(h);
    System.out.println(p[0].data + " " + p[1].data);
  }
}
