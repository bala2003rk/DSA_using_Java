package Hash_Table.Important_Problems;

import java.util.HashMap;

/**
 * 33. Find All Anagrams
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P33 {

  static void run() {
    HashMap<String, Integer> map = new HashMap<>();
    map.put("apple", 10);
    map.put("banana", 20);
    System.out.println(map);
  }

  public static void main(String[] args) {
    run();
  }
}
