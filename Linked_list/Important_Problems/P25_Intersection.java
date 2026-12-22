package Linked_list.Important_Problems;

/** Intersection of two lists. O(n+m): equalize traversals by switching heads. */
public class P25_Intersection {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node intersection(Node a, Node b) {
    Node p = a,
      q = b;
    while (p != q) {
      p = p == null ? b : p.next;
      q = q == null ? a : q.next;
    }
    return p;
  }

  public static void main(String[] args) {
    Node c = new Node(8);
    c.next = new Node(10);
    Node a = new Node(3);
    a.next = c;
    Node b = new Node(7);
    b.next = c;
    System.out.println(intersection(a, b).data);
  }
}
