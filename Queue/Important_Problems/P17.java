package Queue.Important_Problems;

import java.util.ArrayDeque;

/**
 * 17. Shortest Path Unweighted
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P17 {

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
