package Linked_list.Important_Problems;

/** Count occurrences. O(n): traverse and compare each node value. */
public class P20_CountOccurrences {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static int count(Node h, int v) {
    int c = 0;
    for (Node t = h; t != null; t = t.next) if (t.data == v) c++;
    return c;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(2);
    h.next.next.next = new Node(3);
    System.out.println(count(h, 2));
  }
}
