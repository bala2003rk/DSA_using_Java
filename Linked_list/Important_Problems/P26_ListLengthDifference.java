package Linked_list.Important_Problems;

/** Intersection using length difference. O(n+m): skip extra nodes in the longer list. */
public class P26_ListLengthDifference {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static int len(Node h) {
    int n = 0;
    for (; h != null; h = h.next) n++;
    return n;
  }

  static Node intersection(Node a, Node b) {
    int d = len(a) - len(b);
    if (d > 0) while (d-- > 0) a = a.next;
    else while (d++ < 0) b = b.next;
    while (a != null && a != b) {
      a = a.next;
      b = b.next;
    }
    return a;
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
