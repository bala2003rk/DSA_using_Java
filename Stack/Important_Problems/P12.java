package Stack.Important_Problems;

import java.util.ArrayDeque;

/**
 * 12. Infix to Prefix
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P12 {

  static class MinS {

    ArrayDeque<Integer> s = new ArrayDeque<>(),
      m = new ArrayDeque<>();

    void push(int x) {
      s.push(x);
      if (m.isEmpty() || x <= m.peek()) m.push(x);
    }

    int pop() {
      int x = s.pop();
      if (x == m.peek()) m.pop();
      return x;
    }

    int min() {
      return m.peek();
    }
  }

  static void run() {
    MinS s = new MinS();
    s.push(5);
    s.push(2);
    s.push(3);
    System.out.println(s.min());
  }

  public static void main(String[] args) {
    run();
  }
}
