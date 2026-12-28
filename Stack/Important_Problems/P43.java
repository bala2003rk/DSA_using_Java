package Stack.Important_Problems;

import java.util.ArrayDeque;

/**
 * 43. Two Stacks in an Array
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P43 {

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
