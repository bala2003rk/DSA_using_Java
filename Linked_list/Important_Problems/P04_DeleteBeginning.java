package Linked_list.Important_Problems;

/** Delete beginning. O(1): move head to the second node. */
public class P04_DeleteBeginning {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node head;

  static void delete() {
    if (head != null) head = head.next;
  }

  static void print() {
    for (Node t = head; t != null; t = t.next) System.out.print(t.data + " ");
  }

  public static void main(String[] args) {
    head = new Node(1);
    head.next = new Node(2);
    head.next.next = new Node(3);
    delete();
    print();
  }
}
