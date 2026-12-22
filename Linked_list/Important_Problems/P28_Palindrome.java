package Linked_list.Important_Problems;

/** Palindrome. O(n), O(n): copy values and compare in reverse. */
public class P28_Palindrome {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static boolean palindrome(Node h) {
    java.util.ArrayList<Integer> a = new java.util.ArrayList<>();
    for (Node t = h; t != null; t = t.next) a.add(t.data);
    int i = 0,
      j = a.size() - 1;
    while (i < j) if (!a.get(i++).equals(a.get(j--))) return false;
    return true;
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(1);
    System.out.println(palindrome(h));
  }
}
