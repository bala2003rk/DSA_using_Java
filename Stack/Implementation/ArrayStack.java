package Stack.Implementation;

import java.util.EmptyStackException;

/**
 * Fixed-capacity stack backed by an array.
 * Supports the core stack operations plus search, update, clear, and resize.
 */
public class ArrayStack {
  private int[] values;
  private int top = -1;

  public ArrayStack(int capacity) {
    if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
    values = new int[capacity];
  }

  public void push(int value) {
    ensureCapacity();
    values[++top] = value;
  }

  public int pop() {
    ensureNotEmpty();
    int value = values[top];
    values[top--] = 0;
    return value;
  }

  public int peek() {
    ensureNotEmpty();
    return values[top];
  }

  public boolean isEmpty() { return top == -1; }
  public boolean isFull() { return top == values.length - 1; }
  public int size() { return top + 1; }
  public int capacity() { return values.length; }
  public void clear() { java.util.Arrays.fill(values, 0); top = -1; }

  public boolean contains(int value) {
    for (int i = 0; i <= top; i++) if (values[i] == value) return true;
    return false;
  }

  /** Returns a zero-based distance from the top (top is 0), or -1. */
  public int search(int value) {
    for (int i = top, distance = 0; i >= 0; i--, distance++) {
      if (values[i] == value) return distance;
    }
    return -1;
  }

  public boolean updateFromTop(int distance, int newValue) {
    if (distance < 0 || distance > top) return false;
    values[top - distance] = newValue;
    return true;
  }

  public void resize(int newCapacity) {
    if (newCapacity < size()) throw new IllegalArgumentException("New capacity is too small");
    values = java.util.Arrays.copyOf(values, newCapacity);
  }

  private void ensureCapacity() {
    if (!isFull()) return;
    resize(Math.max(1, values.length * 2));
  }

  private void ensureNotEmpty() {
    if (isEmpty()) throw new EmptyStackException();
  }

  public void display() {
    for (int i = top; i >= 0; i--) System.out.print(values[i] + " ");
    System.out.println();
  }

  public static void main(String[] args) {
    ArrayStack stack = new ArrayStack(3);
    stack.push(10); stack.push(20); stack.push(30);
    stack.display();
    System.out.println("Peek=" + stack.peek() + ", search(10)=" + stack.search(10));
    stack.updateFromTop(1, 25);
    stack.pop();
    System.out.println("Size=" + stack.size());
  }
}
