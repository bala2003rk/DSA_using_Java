package Queue.Implementation;

import java.util.ArrayList;
import java.util.NoSuchElementException;

/** Array-backed binary min heap. */
public class MinHeap {
  private final ArrayList<Integer> values = new ArrayList<>();

  public void insert(int value) {
    values.add(value);
    siftUp(values.size() - 1);
  }

  public int extractMin() {
    ensureNotEmpty();
    int minimum = values.get(0);
    int last = values.remove(values.size() - 1);
    if (!values.isEmpty()) {
      values.set(0, last);
      siftDown(0);
    }
    return minimum;
  }

  public int peekMin() { ensureNotEmpty(); return values.get(0); }
  public boolean isEmpty() { return values.isEmpty(); }
  public int size() { return values.size(); }

  public boolean contains(int value) { return values.contains(value); }

  public boolean remove(int value) {
    int index = values.indexOf(value);
    if (index < 0) return false;
    int last = values.remove(values.size() - 1);
    if (index < values.size()) {
      values.set(index, last);
      siftDown(index);
      siftUp(index);
    }
    return true;
  }

  public void clear() { values.clear(); }

  public java.util.List<Integer> toList() { return new ArrayList<>(values); }

  private void siftUp(int index) {
    while (index > 0) {
      int parent = (index - 1) / 2;
      if (values.get(parent) <= values.get(index)) return;
      swap(parent, index);
      index = parent;
    }
  }

  private void siftDown(int index) {
    while (true) {
      int left = index * 2 + 1;
      if (left >= values.size()) return;
      int right = left + 1;
      int smallest = right < values.size() && values.get(right) < values.get(left) ? right : left;
      if (values.get(index) <= values.get(smallest)) return;
      swap(index, smallest);
      index = smallest;
    }
  }

  private void swap(int i, int j) {
    int temporary = values.get(i);
    values.set(i, values.get(j));
    values.set(j, temporary);
  }

  private void ensureNotEmpty() {
    if (isEmpty()) throw new NoSuchElementException("Heap is empty");
  }

  public static void main(String[] args) {
    MinHeap heap = new MinHeap();
    heap.insert(50); heap.insert(10); heap.insert(30); heap.insert(20);
    System.out.println("Peek=" + heap.peekMin());
    System.out.println("Extract=" + heap.extractMin());
  }
}
