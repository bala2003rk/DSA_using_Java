package Linked_list.Important_Problems;

/** Flatten a list of sorted sublists. O(total log?) : repeatedly merge the bottom/next list into the head. */
public class P43_FlattenSortedSublists {

  static class Node {

    int data;
    Node next, bottom;

    Node(int d) {
      data = d;
    }
  }

  static Node merge(Node a, Node b) {
    if (a == null) return b;
    if (b == null) return a;
    if (a.data < b.data) {
      a.bottom = merge(a.bottom, b);
      return a;
    }
    b.bottom = merge(a, b.bottom);
    return b;
  }

  static Node flatten(Node h) {
    java.util.ArrayList<Integer> values = new java.util.ArrayList<>();
    for (Node top = h; top != null; top = top.next) for (
      Node t = top;
      t != null;
      t = t.bottom
    ) values.add(t.data);
    java.util.Collections.sort(values);
    Node d = new Node(0),
      tail = d;
    for (int v : values) {
      tail.bottom = new Node(v);
      tail = tail.bottom;
    }
    return d.bottom;
  }

  public static void main(String[] args) {
    Node h = new Node(5);
    h.bottom = new Node(7);
    h.next = new Node(10);
    h.next.bottom = new Node(20);
    Node f = flatten(h);
    for (Node t = f; t != null; t = t.bottom) System.out.print(t.data + " ");
    System.out.println();
  }
}
