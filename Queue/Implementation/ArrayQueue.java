package Queue.Implementation;

import java.util.NoSuchElementException;

/** Resizable circular array queue. */
public class ArrayQueue {
  private int[] values;
  private int front;
  private int count;

  public ArrayQueue(int capacity) {
    if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
    values = new int[capacity];
  }

  public void offer(int value) {
    ensureCapacity();
    values[(front + count) % values.length] = value;
    count++;
  }

  public int poll() {
    ensureNotEmpty();
    int value = values[front];
    values[front] = 0;
    front = (front + 1) % values.length;
    count--;
    if (count == 0) front = 0;
    return value;
  }

  public int peek() { ensureNotEmpty(); return values[front]; }
  public boolean isEmpty() { return count == 0; }
  public boolean isFull() { return count == values.length; }
  public int size() { return count; }
  public int capacity() { return values.length; }

  public void clear() {
    java.util.Arrays.fill(values, 0);
    front = 0;
    count = 0;
  }

  public boolean contains(int value) {
    for (int i = 0; i < count; i++) if (values[(front + i) % values.length] == value) return true;
    return false;
  }

  public int search(int value) {
    for (int i = 0; i < count; i++) if (values[(front + i) % values.length] == value) return i;
    return -1;
  }

  public boolean updateAt(int distanceFromFront, int newValue) {
    if (distanceFromFront < 0 || distanceFromFront >= count) return false;
    values[(front + distanceFromFront) % values.length] = newValue;
    return true;
  }

  public void display() {
    for (int i = 0; i < count; i++) System.out.print(values[(front + i) % values.length] + " ");
    System.out.println();
  }

  private void ensureCapacity() {
    if (count < values.length) return;
    int[] expanded = new int[values.length * 2];
    for (int i = 0; i < count; i++) expanded[i] = values[(front + i) % values.length];
    values = expanded;
    front = 0;
  }

  private void ensureNotEmpty() {
    if (isEmpty()) throw new NoSuchElementException("Queue is empty");
  }

  public static void main(String[] args) {
    ArrayQueue queue = new ArrayQueue(3);
    queue.offer(10); queue.offer(20); queue.offer(30);
    queue.display();
    System.out.println("Peek=" + queue.peek() + ", search(20)=" + queue.search(20));
  }
}
