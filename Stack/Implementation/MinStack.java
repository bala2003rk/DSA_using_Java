package Stack.Implementation;

import java.util.EmptyStackException;

/** Stack whose minimum can be queried in O(1). */
public class MinStack {
  private final java.util.ArrayDeque<Integer> values = new java.util.ArrayDeque<>();
  private final java.util.ArrayDeque<Integer> minimums = new java.util.ArrayDeque<>();

  public void push(int value) {
    values.push(value);
    if (minimums.isEmpty() || value <= minimums.peek()) minimums.push(value);
  }

  public int pop() {
    ensureNotEmpty();
    int value = values.pop();
    if (value == minimums.peek()) minimums.pop();
    return value;
  }

  public int top() { ensureNotEmpty(); return values.peek(); }
  public int getMin() { ensureNotEmpty(); return minimums.peek(); }
  public boolean isEmpty() { return values.isEmpty(); }
  public int size() { return values.size(); }

  private void ensureNotEmpty() {
    if (isEmpty()) throw new EmptyStackException();
  }

  public static void main(String[] args) {
    MinStack stack = new MinStack();
    stack.push(5); stack.push(3); stack.push(7); stack.push(3);
    System.out.println("Min=" + stack.getMin());
    stack.pop(); stack.pop();
    System.out.println("Min=" + stack.getMin());
  }
}
