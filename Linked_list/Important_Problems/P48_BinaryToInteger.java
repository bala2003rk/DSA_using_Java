package Linked_list.Important_Problems;

/** Binary number to integer. O(n): shift existing result left and OR the current bit. */
public class P48_BinaryToInteger {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static int toInt(Node h) {
    int r = 0;
    for (Node t = h; t != null; t = t.next) r = (r << 1) | t.data;
    return r;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(0);
    h.next.next = new Node(1);
    System.out.println(toInt(h));
  }
}
