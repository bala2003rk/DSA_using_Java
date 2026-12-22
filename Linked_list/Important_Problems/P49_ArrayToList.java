package Linked_list.Important_Problems;

/** Convert array to singly linked list. O(n): append each array element. */
public class P49_ArrayToList {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node fromArray(int[] a) {
    Node d = new Node(0),
      t = d;
    for (int x : a) {
      t.next = new Node(x);
      t = t.next;
    }
    return d.next;
  }

  public static void main(String[] args) {
    for (
      Node t = fromArray(new int[] { 1, 2, 3 });
      t != null;
      t = t.next
    ) System.out.print(t.data + " ");
  }
}
