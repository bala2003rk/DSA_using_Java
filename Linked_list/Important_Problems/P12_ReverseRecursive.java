package Linked_list.Important_Problems;

/** Reverse recursively. O(n), O(n) call stack: reverse rest, then append current. */
public class P12_ReverseRecursive {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node reverse(Node h) {
    if (h == null || h.next == null) return h;
    Node r = reverse(h.next);
    h.next.next = h;
    h.next = null;
    return r;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    for (Node t = reverse(h); t != null; t = t.next) System.out.print(
      t.data + " "
    );
  }
}
