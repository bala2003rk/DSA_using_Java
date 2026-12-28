package Queue.Important_Problems;

/**
 * 31. Open lock
 *
 * Interview focus: understand invariants, edge cases, and complexity.
 * Approach: apply the operations and invariants of Queue.
 */
public class P31 {
  public static void main(String[] args) {
    java.util.ArrayDeque<Integer> q = new java.util.ArrayDeque<>(); q.offer(10); q.offer(20); System.out.println(q.peek());
  }
}
