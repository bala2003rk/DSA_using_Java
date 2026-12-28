package Hash_Table.Important_Problems;

import java.util.HashMap;

/**
 * 46. Encode and Decode Strings
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P46 {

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
