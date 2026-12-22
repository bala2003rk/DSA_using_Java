package Linked_list.Important_Problems;

/** Remove duplicates in an unsorted list. O(n) average using a HashSet. */
public class P19_RemoveDuplicatesUnsorted {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node remove(Node h) {
    java.util.HashSet<Integer> s = new java.util.HashSet<>();
    Node p = null,
      t = h;
    while (t != null) {
      if (s.contains(t.data)) p.next = t.next;
      else {
        s.add(t.data);
        p = t;
      }
      t = t.next;
    }
    return h;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(1);
    h.next.next.next = new Node(3);
    for (Node t = remove(h); t != null; t = t.next) System.out.print(
      t.data + " "
    );
  }
}
