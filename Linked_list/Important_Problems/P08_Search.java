package Linked_list.Important_Problems;

/** Search. O(n): return true if a value occurs in the list. */
public class P08_Search {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static boolean search(Node head, int value) {
    for (Node t = head; t != null; t = t.next) if (t.data == value) return true;
    return false;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    System.out.println(search(h, 2));
  }
}
