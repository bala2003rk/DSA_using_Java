package Stack.Implementation;

import java.util.EmptyStackException;

/** Singly-linked stack; the top is the linked-list head. */
public class LinkedStack {
  private static class Node {
    int value;
    Node next;
    Node(int value) { this.value = value; }
  }

  private Node top;
  private int count;

  public void push(int value) {
    Node node = new Node(value);
    node.next = top;
    top = node;
    count++;
  }

  public int pop() {
    ensureNotEmpty();
    int value = top.value;
    top = top.next;
    count--;
    return value;
  }

  public int peek() {
    ensureNotEmpty();
    return top.value;
  }

  public boolean isEmpty() { return top == null; }
  public int size() { return count; }
  public void clear() { top = null; count = 0; }

  public boolean contains(int value) {
    for (Node current = top; current != null; current = current.next) {
      if (current.value == value) return true;
    }
    return false;
  }

  public int search(int value) {
    int distance = 0;
    for (Node current = top; current != null; current = current.next, distance++) {
      if (current.value == value) return distance;
    }
    return -1;
  }

  public boolean updateFromTop(int distance, int newValue) {
    if (distance < 0) return false;
    Node current = top;
    for (int i = 0; i < distance && current != null; i++) current = current.next;
    if (current == null) return false;
    current.value = newValue;
    return true;
  }

  public void display() {
    for (Node current = top; current != null; current = current.next) {
      System.out.print(current.value + " ");
    }
    System.out.println();
  }

  private void ensureNotEmpty() {
    if (isEmpty()) throw new EmptyStackException();
  }

  public static void main(String[] args) {
    LinkedStack stack = new LinkedStack();
    stack.push(10); stack.push(20); stack.push(30);
    stack.display();
    System.out.println("Peek=" + stack.peek() + ", search(10)=" + stack.search(10));
  }
}
