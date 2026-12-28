package Queue.Implementation;

import java.util.NoSuchElementException;

/** Doubly-linked deque supporting operations at both ends. */
public class DoublyLinkedDeque {
  private static class Node {
    int value;
    Node previous;
    Node next;
    Node(int value) { this.value = value; }
  }

  private Node head;
  private Node tail;
  private int count;

  public void addFirst(int value) {
    Node node = new Node(value);
    if (head == null) head = tail = node;
    else { node.next = head; head.previous = node; head = node; }
    count++;
  }

  public void addLast(int value) {
    Node node = new Node(value);
    if (tail == null) head = tail = node;
    else { tail.next = node; node.previous = tail; tail = node; }
    count++;
  }

  public int removeFirst() {
    ensureNotEmpty();
    int value = head.value;
    head = head.next;
    if (head == null) tail = null;
    else head.previous = null;
    count--;
    return value;
  }

  public int removeLast() {
    ensureNotEmpty();
    int value = tail.value;
    tail = tail.previous;
    if (tail == null) head = null;
    else tail.next = null;
    count--;
    return value;
  }

  public int peekFirst() { ensureNotEmpty(); return head.value; }
  public int peekLast() { ensureNotEmpty(); return tail.value; }
  public boolean isEmpty() { return count == 0; }
  public int size() { return count; }
  public void clear() { head = tail = null; count = 0; }

  public boolean contains(int value) {
    for (Node node = head; node != null; node = node.next) if (node.value == value) return true;
    return false;
  }

  public void displayForward() {
    for (Node node = head; node != null; node = node.next) System.out.print(node.value + " ");
    System.out.println();
  }

  public void displayBackward() {
    for (Node node = tail; node != null; node = node.previous) System.out.print(node.value + " ");
    System.out.println();
  }

  private void ensureNotEmpty() {
    if (isEmpty()) throw new NoSuchElementException("Deque is empty");
  }

  public static void main(String[] args) {
    DoublyLinkedDeque deque = new DoublyLinkedDeque();
    deque.addLast(10); deque.addLast(20); deque.addFirst(5);
    deque.displayForward();
    deque.displayBackward();
  }
}
