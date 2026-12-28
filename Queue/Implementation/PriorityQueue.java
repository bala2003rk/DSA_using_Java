package Queue.Implementation;

import java.util.Comparator;

/** Comparator-based priority queue backed by Java's heap implementation. */
public class PriorityQueue<T> {
  private final java.util.PriorityQueue<T> values;

  public PriorityQueue(Comparator<? super T> comparator) {
    values = new java.util.PriorityQueue<>(comparator);
  }

  public void offer(T value) { values.offer(value); }
  public T poll() { return values.poll(); }
  public T peek() { return values.peek(); }
  public boolean remove(T value) { return values.remove(value); }
  public boolean contains(T value) { return values.contains(value); }
  public boolean isEmpty() { return values.isEmpty(); }
  public int size() { return values.size(); }
  public void clear() { values.clear(); }

  public static void main(String[] args) {
    PriorityQueue<Integer> queue = new PriorityQueue<>(Integer::compare);
    queue.offer(30); queue.offer(10); queue.offer(20);
    System.out.println(queue.poll() + " " + queue.poll());
  }
}
