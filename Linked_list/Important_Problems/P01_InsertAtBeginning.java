package Linked_list.Important_Problems;

/** Insert at beginning. O(1): create a node and make it the new head. */
public class P01_InsertAtBeginning {

  static class Node {

    int data;
    Node next;

    Node(int data) {
      this.data = data;
    }
  }

  static Node head;

  static void insert(int data) {
    Node n = new Node(data);
    n.next = head;
    head = n;
  }

  static void print() {
    for (Node t = head; t != null; t = t.next) System.out.print(t.data + " ");
  }

  public static void main(String[] args) {
    insert(3);
    insert(2);
    insert(1);
    print();
  }
}
