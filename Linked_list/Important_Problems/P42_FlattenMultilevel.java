package Linked_list.Important_Problems;

/** Flatten multilevel list. O(n): recursively append each node's child to the tail of the next chain. */
public class P42_FlattenMultilevel {

  static class Node {

    int data;
    Node next, child;

    Node(int d) {
      data = d;
    }
  }

  static Node flatten(Node h) {
    if (h == null) return null;
    Node t = h;
    while (t != null) {
      if (t.child != null) {
        Node n = t.next;
        t.next = flatten(t.child);
        t.child = null;
        Node tail = t;
        while (tail.next != null) tail = tail.next;
        tail.next = n;
      }
      t = t.next;
    }
    return h;
  }

  public static void main(String[] args) {
    Node h = new Node(1),
      c = new Node(2);
    h.next = new Node(3);
    h.child = c;
    Node f = flatten(h);
    System.out.print(f.data + " " + f.next.data + " " + f.next.next.data);
  }
}
