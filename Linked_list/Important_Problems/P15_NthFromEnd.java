package Linked_list.Important_Problems;

/** Kth node from end. O(n): advance fast k nodes, then move both pointers. */
public class P15_NthFromEnd {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node nthFromEnd(Node h, int k) {
    Node f = h,
      s = h;
    for (int i = 0; i < k && f != null; i++) f = f.next;
    if (f == null) return k == 0 ? null : s;
    while (f != null) {
      s = s.next;
      f = f.next;
    }
    return s;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    h.next.next.next = new Node(4);
    System.out.println(nthFromEnd(h, 2).data);
  }
}
