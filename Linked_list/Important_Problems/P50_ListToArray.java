package Linked_list.Important_Problems;

/** Convert linked list to array. O(n): first count nodes, then fill in traversal order. */
public class P50_ListToArray {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static int[] toArray(Node h) {
    int n = 0;
    for (Node t = h; t != null; t = t.next) n++;
    int[] a = new int[n];
    int i = 0;
    for (Node t = h; t != null; t = t.next) a[i++] = t.data;
    return a;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(3);
    for (int x : toArray(h)) System.out.print(x + " ");
  }
}
