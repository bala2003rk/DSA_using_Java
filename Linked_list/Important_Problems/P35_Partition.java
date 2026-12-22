package Linked_list.Important_Problems;

/** Partition around x. O(n): nodes below x precede nodes not below x, preserving relative order. */
public class P35_Partition {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node partition(Node h, int x) {
    Node ld = new Node(0),
      gd = new Node(0),
      l = ld,
      g = gd;
    for (Node t = h; t != null; ) {
      Node n = t.next;
      t.next = null;
      if (t.data < x) {
        l.next = t;
        l = t;
      } else {
        g.next = t;
        g = t;
      }
      t = n;
    }
    l.next = gd.next;
    return ld.next;
  }

  public static void main(String[] args) {
    Node h = new Node(3);
    h.next = new Node(5);
    h.next.next = new Node(8);
    h.next.next.next = new Node(5);
    h.next.next.next.next = new Node(10);
    h.next.next.next.next.next = new Node(2);
    h.next.next.next.next.next.next = new Node(1);
    for (Node t = partition(h, 5); t != null; t = t.next) System.out.print(
      t.data + " "
    );
  }
}
