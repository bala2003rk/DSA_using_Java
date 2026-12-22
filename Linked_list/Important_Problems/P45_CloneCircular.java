package Linked_list.Important_Problems;

/** Clone circular list. O(n): copy nodes beside originals, link clones, detach. */
public class P45_CloneCircular {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node clone(Node h) {
    if (h == null) return null;
    java.util.IdentityHashMap<Node, Node> map =
      new java.util.IdentityHashMap<>();
    Node t = h;
    do {
      map.put(t, new Node(t.data));
      t = t.next;
    } while (t != h);
    t = h;
    do {
      map.get(t).next = map.get(t.next);
      t = t.next;
    } while (t != h);
    return map.get(h);
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    h.next.next.next = h;
    Node c = clone(h);
    System.out.println(c.data + " " + c.next.data + " " + c.next.next.data);
  }
}
