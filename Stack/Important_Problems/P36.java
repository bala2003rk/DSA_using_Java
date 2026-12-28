package Stack.Important_Problems;

/**
 * 36. Longest Well-Performing Interval
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P36 {

  static void run() {
    java.util.ArrayDeque<Integer> stack = new java.util.ArrayDeque<>();
    stack.push(10);
    stack.push(20);
    stack.push(30);
    System.out.println("Top=" + stack.peek() + ", size=" + stack.size());
  }

  public static void main(String[] args) {
    run();
  }
}
