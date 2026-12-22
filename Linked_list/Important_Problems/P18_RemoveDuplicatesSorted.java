package Linked_list.Important_Problems;

/** Remove duplicates in a sorted list. O(n): compare adjacent nodes. */
public class P18_RemoveDuplicatesSorted {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node remove(Node h) {
    Node t = h;
    while (t != null && t.next != null) {
      if (t.data == t.next.data) t.next = t.next.next;
      else t = t.next;
    }
    return h;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(1);
    h.next.next = new Node(2);
    h.next.next.next = new Node(2);
    for (Node t = remove(h); t != null; t = t.next) System.out.print(
      t.data + " "
    );
  }
}
