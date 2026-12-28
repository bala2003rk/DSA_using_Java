package Queue.Important_Problems;

import java.util.ArrayDeque;

/**
 * 7. Queue Using Stacks
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P07 {

  static class QStacks {

    ArrayDeque<Integer> a = new ArrayDeque<>(),
      b = new ArrayDeque<>();

    void offer(int x) {
      a.push(x);
    }

    int poll() {
      if (b.isEmpty()) while (!a.isEmpty()) b.push(a.pop());
      return b.pop();
    }
  }

  static void run() {
    QStacks q = new QStacks();
    q.offer(1);
    q.offer(2);
    System.out.println(q.poll());
  }

  public static void main(String[] args) {
    run();
  }
}
