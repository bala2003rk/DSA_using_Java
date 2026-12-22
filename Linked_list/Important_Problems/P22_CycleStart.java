package Linked_list.Important_Problems;

/** Cycle start. O(n): meet with Floyd, then reset one pointer and move both one step. */
public class P22_CycleStart {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node cycleStart(Node h) {
    Node s = h,
      f = h;
    while (f != null && f.next != null) {
      s = s.next;
      f = f.next.next;
      if (s == f) {
        s = h;
        while (s != f) {
          s = s.next;
          f = f.next;
        }
        return s;
      }
    }
    return null;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    h.next.next.next = h.next;
    Node r = cycleStart(h);
    System.out.println(r == null ? null : r.data);
  }
}
