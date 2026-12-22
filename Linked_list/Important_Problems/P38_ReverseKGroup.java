package Linked_list.Important_Problems;

/** Reverse in groups of k. O(n): reverse complete groups, leave a short tail unchanged. */
public class P38_ReverseKGroup {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node reverse(Node h, int k) {
    Node check = h;
    for (int i = 0; i < k; i++) {
      if (check == null) return h;
      check = check.next;
    }
    Node p = null,
      c = h;
    for (int i = 0; i < k; i++) {
      Node n = c.next;
      c.next = p;
      p = c;
      c = n;
    }
    h.next = reverse(c, k);
    return p;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    h.next.next.next = new Node(4);
    h.next.next.next.next = new Node(5);
    for (Node t = reverse(h, 2); t != null; t = t.next) System.out.print(
      t.data + " "
    );
  }
}
