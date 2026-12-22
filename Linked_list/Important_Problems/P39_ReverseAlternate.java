package Linked_list.Important_Problems;

/** Reverse alternate K-sized groups (k=2). O(n): reverse the first two, then skip the next two. */
public class P39_ReverseAlternate {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node solve(Node h) {
    Node d = new Node(0),
      prev = d,
      dummy = d;
    prev.next = h;
    while (h != null) {
      Node a = h,
        b = h.next;
      if (b == null) break;
      h.next = b.next;
      b.next = a;
      a.next = h.next;
      prev.next = b;
      prev = a;
      h = a.next;
      if (h == null) break;
    }
    return dummy.next;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    h.next.next.next = new Node(4);
    h.next.next.next.next = new Node(5);
    for (Node t = solve(h); t != null; t = t.next) System.out.print(
      t.data + " "
    );
  }
}
