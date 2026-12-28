package Hash_Table.Implementation;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/** String-to-integer hash map using linear probing. */
public class OpenAddressingHashMap {
  private static class Entry {
    final String key;
    int value;

    Entry(String key, int value) {
      this.key = key;
      this.value = value;
    }
  }

  private Entry[] table;
  private boolean[] deleted;
  private int size;
  private final double maximumLoadFactor;

  @SuppressWarnings("unchecked")
  public OpenAddressingHashMap(int initialCapacity, double maximumLoadFactor) {
    if (initialCapacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
    if (maximumLoadFactor <= 0 || maximumLoadFactor >= 1) throw new IllegalArgumentException("Load factor must be between 0 and 1");
    table = new Entry[initialCapacity];
    deleted = new boolean[initialCapacity];
    this.maximumLoadFactor = maximumLoadFactor;
  }

  public OpenAddressingHashMap(int initialCapacity) {
    this(initialCapacity, 0.6);
  }

  public Integer put(String key, int value) {
    validateKey(key);
    if ((double) (size + 1) / table.length >= maximumLoadFactor) rehash(table.length * 2);
    int index = findSlot(key);
    if (table[index] != null) {
      int previous = table[index].value;
      table[index].value = value;
      return previous;
    }
    table[index] = new Entry(key, value);
    deleted[index] = false;
    size++;
    return null;
  }

  public Integer get(String key) {
    validateKey(key);
    int index = findKey(key);
    return index < 0 ? null : table[index].value;
  }

  public boolean containsKey(String key) {
    validateKey(key);
    return findKey(key) >= 0;
  }

  public Integer remove(String key) {
    validateKey(key);
    int index = findKey(key);
    if (index < 0) throw new NoSuchElementException("Key not found");
    int value = table[index].value;
    table[index] = null;
    deleted[index] = true;
    size--;
    return value;
  }

  public void clear() {
    java.util.Arrays.fill(table, null);
    java.util.Arrays.fill(deleted, false);
    size = 0;
  }

  public int size() { return size; }
  public boolean isEmpty() { return size == 0; }
  public int capacity() { return table.length; }
  public double loadFactor() { return (double) size / table.length; }

  public List<String> keys() {
    List<String> keys = new ArrayList<>(size);
    for (Entry entry : table) if (entry != null) keys.add(entry.key);
    return keys;
  }

  private int findSlot(String key) {
    int start = bucketIndex(key);
    for (int i = 0; i < table.length; i++) {
      int index = (start + i) % table.length;
      if (table[index] == null) return index;
      if (table[index].key.equals(key)) return index;
    }
    throw new RuntimeException("Hash table is full");
  }

  private int findKey(String key) {
    int start = bucketIndex(key);
    for (int i = 0; i < table.length; i++) {
      int index = (start + i) % table.length;
      if (table[index] == null && !deleted[index]) return -1;
      if (table[index] != null && table[index].key.equals(key)) return index;
    }
    return -1;
  }

  @SuppressWarnings("unchecked")
  private void rehash(int newCapacity) {
    Entry[] oldTable = table;
    table = new Entry[newCapacity];
    deleted = new boolean[newCapacity];
    size = 0;
    for (Entry entry : oldTable) if (entry != null) put(entry.key, entry.value);
  }

  private int bucketIndex(String key) {
    return Math.floorMod(key.hashCode(), table.length);
  }

  private void validateKey(String key) {
    if (key == null) throw new NullPointerException("Key cannot be null");
  }

  public static void main(String[] args) {
    OpenAddressingHashMap map = new OpenAddressingHashMap(8);
    map.put("apple", 10);
    map.put("banana", 20);
    map.put("cherry", 30);
    map.remove("banana");
    System.out.println(map.keys());
    System.out.println("apple=" + map.get("apple"));
  }
}
