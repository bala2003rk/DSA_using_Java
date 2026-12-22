package Linked_list.Important_Problems;

/** Rotate right by k. O(n): make it circular, move k positions from the head, detach. */
public class P44_RotateRight {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node rotate(Node h, int k) {
    if (h == null || h.next == null || k == 0) return h;
    int n = 1;
    Node tail = h;
    while (tail.next != null) {
      n++;
      tail = tail.next;
    }
    k %= n;
    if (k == 0) return h;
    tail.next = h;
    Node p = h;
    for (int i = 1; i < n - k; i++) p = p.next;
    Node nh = p.next;
    p.next = null;
    return nh;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    h.next.next.next = new Node(4);
    h.next.next.next.next = new Node(5);
    for (Node t = rotate(h, 2); t != null; t = t.next) System.out.print(
      t.data + " "
    );
  }
}
