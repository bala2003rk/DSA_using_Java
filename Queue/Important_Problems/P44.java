package Queue.Important_Problems;

import java.util.ArrayDeque;

/**
 * 44. Find Median from Data Stream
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P44 {

  static void run() {
    ArrayDeque<Integer> queue = new ArrayDeque<>();
    queue.offer(10);
    queue.offer(20);
    System.out.println("Front=" + queue.peek() + ", size=" + queue.size());
  }

  public static void main(String[] args) {
    run();
  }
}
