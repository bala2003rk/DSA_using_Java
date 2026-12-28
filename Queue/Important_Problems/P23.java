package Queue.Important_Problems;

/**
 * 23. Moving Average
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P23 {

  static void run() {
    java.util.ArrayDeque<Integer> queue = new java.util.ArrayDeque<>();
    queue.offer(10);
    queue.offer(20);
    System.out.println("Front=" + queue.peek() + ", size=" + queue.size());
  }

  public static void main(String[] args) {
    run();
  }
}
