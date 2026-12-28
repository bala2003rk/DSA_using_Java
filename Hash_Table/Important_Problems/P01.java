package Hash_Table.Important_Problems;

/**
 * 1. Separate Chaining Map
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P01 {

  static void run() {
    java.util.HashMap<String, Integer> map = new java.util.HashMap<>();
    map.put("apple", 10);
    map.put("banana", 20);
    System.out.println(map);
  }

  public static void main(String[] args) {
    run();
  }
}
