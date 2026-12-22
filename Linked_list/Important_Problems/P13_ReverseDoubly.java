package Linked_list.Important_Problems;

/** Reverse doubly linked list. O(n): swap previous and next for every node. */
public class P13_ReverseDoubly {

  static class Node {

    int data;
    Node prev, next;

    Node(int d) {
      data = d;
    }
  }

  static Node reverse(Node h) {
    Node t = h,
      newHead = h,
      temp = null;
    while (t != null) {
      temp = t.prev;
      t.prev = t.next;
      t.next = temp;
      newHead = t;
      t = t.prev;
    }
    return newHead;
  }

  public static void main(String[] args) {
    Node a = new Node(1),
      b = new Node(2),
      c = new Node(3);
    a.next = b;
    b.prev = a;
    b.next = c;
    c.prev = b;
    Node h = reverse(a);
    for (; h != null; h = h.next) System.out.print(h.data + " ");
  }
}
