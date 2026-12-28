package Stack.Important_Problems;

/**
 * 3. Valid Parentheses
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P03 {

  static boolean valid(String s) {
    java.util.ArrayDeque<Character> st = new java.util.ArrayDeque<>();
    for (char c : s.toCharArray()) {
      if (c == '(' || c == '{' || c == '[') st.push(c);
      else {
        if (st.isEmpty()) return false;
        char o = st.pop();
        if (
          (c == ')' && o != '(') ||
          (c == '}' && o != '{') ||
          (c == ']' && o != '[')
        ) return false;
      }
    }
    return st.isEmpty();
  }

  static void run() {
    System.out.println(valid("( [ ] ) ".replaceAll(" ", "")));
  }

  public static void main(String[] args) {
    run();
  }
}
