package Linked_list.Important_Problems;

/** Cycle length. O(n): after slow/fast meet, advance once around until meeting again. */
public class P23_CycleLength {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static int cycleLength(Node h) {
    Node s = h,
      f = h;
    while (f != null && f.next != null) {
      s = s.next;
      f = f.next.next;
      if (s == f) {
        int n = 1;
        for (f = f.next; f != s; f = f.next) n++;
        return n;
      }
    }
    return 0;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    h.next.next.next = h.next;
    System.out.println(cycleLength(h));
  }
}
