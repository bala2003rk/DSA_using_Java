package Linked_list.Important_Problems;

/** Remove nth node from end. O(n): dummy plus fast/slow pointers. */
public class P16_RemoveNthFromEnd {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node remove(Node h, int n) {
    Node d = new Node(0);
    d.next = h;
    Node f = d,
      s = d;
    for (int i = 0; i <= n; i++) f = f.next;
    while (f != null) {
      f = f.next;
      s = s.next;
    }
    s.next = s.next.next;
    return d.next;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    h.next.next.next = new Node(4);
    for (Node t = remove(h, 2); t != null; t = t.next) System.out.print(
      t.data + " "
    );
  }
}
