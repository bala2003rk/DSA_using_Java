package Linked_list.Important_Problems;

/** Recursive palindrome check. O(n), O(n): recursively compare from end using the left-side reference. */
public class P29_PalindromeRecursive {

  static class Node {

    int data;
    Node next;

    Node(int d) {
      data = d;
    }
  }

  static Node left;

  static boolean rec(Node right) {
    if (right == null) return true;
    if (!rec(right.next) || right.data != left.data) return false;
    left = left.next;
    return true;
  }

  static boolean palindrome(Node h) {
    left = h;
    return rec(h);
  }

  public static void main(String[] args) {
    Node h = new Node(1);
    h.next = new Node(2);
    h.next.next = new Node(1);
    System.out.println(palindrome(h));
  }
}
