package Linked_list.Important_Problems;

/** Pair sum. O(n): HashSet finds a complement of target. */
public class P27_PairSum {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static boolean hasPair(Node h, int target) {
    java.util.HashSet<Integer> s = new java.util.HashSet<>();
    for (Node t = h; t != null; t = t.next) {
      if (s.contains(target - t.data)) return true;
      s.add(t.data);
    }
    return false;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    h.next.next.next = new Node(4);
    System.out.println(hasPair(h, 7));
  }
}
