package Queue.Implementation;

import java.util.ArrayDeque;

/** FIFO queue implemented using two LIFO stacks. */
public class QueueUsingStacks {
  private final ArrayDeque<Integer> input = new ArrayDeque<>();
  private final ArrayDeque<Integer> output = new ArrayDeque<>();

  public void offer(int value) { input.push(value); }

  public int poll() {
    moveInputToOutput();
    if (output.isEmpty()) throw new java.util.NoSuchElementException("Queue is empty");
    return output.pop();
  }

  public int peek() {
    moveInputToOutput();
    if (output.isEmpty()) throw new java.util.NoSuchElementException("Queue is empty");
    return output.peek();
  }

  public boolean isEmpty() { return input.isEmpty() && output.isEmpty(); }
  public int size() { return input.size() + output.size(); }

  private void moveInputToOutput() {
    if (output.isEmpty()) while (!input.isEmpty()) output.push(input.pop());
  }

  public static void main(String[] args) {
    QueueUsingStacks queue = new QueueUsingStacks();
    queue.offer(10); queue.offer(20); queue.offer(30);
    System.out.println(queue.poll() + " " + queue.peek());
  }
}
