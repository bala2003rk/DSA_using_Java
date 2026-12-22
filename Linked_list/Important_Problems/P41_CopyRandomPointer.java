package Linked_list.Important_Problems;

/** Copy list with random pointers. O(n): interleave clones, assign random pointers, then detach. */
public class P41_CopyRandomPointer {

  static class Node {

    int data;
    Node next, random;

    Node(int d) {
      data = d;
    }
  }

  static Node copy(Node h) {
    if (h == null) return null;
    for (Node t = h; t != null; ) {
      Node c = new Node(t.data);
      c.next = t.next;
      t.next = c;
      t = c.next;
    }
    for (Node t = h; t != null; t = t.next.next) if (
      t.random != null
    ) t.next.random = t.random.next;
    Node nh = h.next,
      t = h,
      n = h.next;
    while (t != null) {
      t.next = n.next;
      t = t.next;
      if (t != null) {
        n.next = t.next;
        n = n.next;
      }
    }
    return nh;
  }

  public static void main(String[] args) {
    Node a = new Node(1),
      b = new Node(2);
    a.next = b;
    a.random = b;
    b.random = a;
    Node c = copy(a);
    System.out.println(c.data + " " + c.random.data);
  }
}
