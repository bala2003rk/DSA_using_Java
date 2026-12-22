package Linked_list.Important_Problems;

/** Remove all occurrences of value. O(n): dummy node safely removes head occurrences. */
public class P17_RemoveAllValue {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node remove(Node h, int v) {
    Node d = new Node(0);
    d.next = h;
    Node t = d;
    while (t.next != null) {
      if (t.next.data == v) t.next = t.next.next;
      else t = t.next;
    }
    return d.next;
  }

  public static void main(String[] args) {
    Node h = new Node(2);
    h.next = new Node(1);
    h.next.next = new Node(2);
    h.next.next.next = new Node(2);
    for (Node t = remove(h, 2); t != null; t = t.next) System.out.print(
      t.data + " "
    );
  }
}
