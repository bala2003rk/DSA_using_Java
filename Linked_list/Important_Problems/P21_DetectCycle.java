package Linked_list.Important_Problems;

/** Detect cycle. O(n): Floyd slow/fast pointers meet if a cycle exists. */
public class P21_DetectCycle {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static boolean hasCycle(Node h) {
    Node s = h,
      f = h;
    while (f != null && f.next != null) {
      s = s.next;
      f = f.next.next;
      if (s == f) return true;
    }
    return false;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    h.next.next.next = h.next;
    System.out.println(hasCycle(h));
  }
}
