package Stack.Important_Problems;

import java.util.ArrayDeque;

/**
 * 35. Minimum Add for Valid Parentheses
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P35 {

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
