package Stack.Important_Problems;

import java.util.ArrayDeque;

/**
 * 38. Trapping Rain Water
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P38 {

  static void run() {
    ArrayDeque<Integer> stack = new ArrayDeque<>();
    stack.push(10);
    stack.push(20);
    stack.push(30);
    System.out.println("Top=" + stack.peek() + ", size=" + stack.size());
  }

  public static void main(String[] args) {
    run();
  }
}
