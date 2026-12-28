package Stack.Important_Problems;

/**
 * 4. Next Greater Element
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P04 {

  static int[] nextGreater(int[] a) {
    int[] r = new int[a.length];
    java.util.Arrays.fill(r, -1);
    java.util.ArrayDeque<Integer> s = new java.util.ArrayDeque<>();
    for (int i = 0; i < a.length; i++) {
      while (!s.isEmpty() && a[s.peek()] < a[i]) r[s.pop()] = a[i];
      s.push(i);
    }
    return r;
  }

  static void run() {
    System.out.println(
      java.util.Arrays.toString(nextGreater(new int[] { 4, 5, 2, 25, 7 }))
    );
  }

  public static void main(String[] args) {
    run();
  }
}
