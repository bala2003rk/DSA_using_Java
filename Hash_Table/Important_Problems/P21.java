package Hash_Table.Important_Problems;

/**
 * 21. LRU Cache
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P21 {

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
