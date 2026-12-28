package Queue.Implementation;

import java.util.NoSuchElementException;

/** Singly-linked FIFO queue with constant-time head/tail operations. */
public class LinkedQueue {
  private static class Node {
    int value;
    Node next;
    Node(int value) { this.value = value; }
  }

  private Node head;
  private Node tail;
  private int count;

  public void offer(int value) {
    Node node = new Node(value);
    if (tail == null) head = tail = node;
    else { tail.next = node; tail = node; }
    count++;
  }

  public int poll() {
    ensureNotEmpty();
    int value = head.value;
    head = head.next;
    if (head == null) tail = null;
    count--;
    return value;
  }

  public int peek() { ensureNotEmpty(); return head.value; }
  public boolean isEmpty() { return head == null; }
  public int size() { return count; }

  public void clear() { head = tail = null; count = 0; }

  public boolean contains(int value) {
    for (Node node = head; node != null; node = node.next) if (node.value == value) return true;
    return false;
  }

  public int search(int value) {
    int distance = 0;
    for (Node node = head; node != null; node = node.next, distance++) if (node.value == value) return distance;
    return -1;
  }

  public boolean updateAt(int distanceFromFront, int newValue) {
    if (distanceFromFront < 0) return false;
    Node node = head;
    for (int i = 0; i < distanceFromFront && node != null; i++) node = node.next;
    if (node == null) return false;
    node.value = newValue;
    return true;
  }

  public void display() {
    for (Node node = head; node != null; node = node.next) System.out.print(node.value + " ");
    System.out.println();
  }

  private void ensureNotEmpty() {
    if (isEmpty()) throw new NoSuchElementException("Queue is empty");
  }

  public static void main(String[] args) {
    LinkedQueue queue = new LinkedQueue();
    queue.offer(10); queue.offer(20); queue.offer(30);
    queue.display();
    System.out.println("Front=" + queue.peek() + ", search(20)=" + queue.search(20));
  }
}
