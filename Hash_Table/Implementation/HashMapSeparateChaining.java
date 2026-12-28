package Hash_Table.Implementation;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;

/** String-to-integer hash map implemented with separate chaining and rehashing. */
public class HashMapSeparateChaining {
  private static class Entry {
    final String key;
    int value;

    Entry(String key, int value) {
      this.key = key;
      this.value = value;
    }
  }

  private LinkedList<Entry>[] buckets;
  private int size;
  private final double maximumLoadFactor;

  @SuppressWarnings("unchecked")
  public HashMapSeparateChaining(int initialCapacity, double maximumLoadFactor) {
    if (initialCapacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
    if (maximumLoadFactor <= 0) throw new IllegalArgumentException("Load factor must be positive");
    buckets = new LinkedList[initialCapacity];
    this.maximumLoadFactor = maximumLoadFactor;
  }

  public HashMapSeparateChaining(int initialCapacity) {
    this(initialCapacity, 0.75);
  }

  public int put(String key, int value) {
    validateKey(key);
    if ((double) (size + 1) / buckets.length > maximumLoadFactor) rehash(buckets.length * 2);

    int index = bucketIndex(key);
    if (buckets[index] == null) buckets[index] = new LinkedList<>();

    for (Entry entry : buckets[index]) {
      if (entry.key.equals(key)) {
        int previous = entry.value;
        entry.value = value;
        return previous;
      }
    }

    buckets[index].add(new Entry(key, value));
    size++;
    return -1;
  }

  public Integer get(String key) {
    validateKey(key);
    LinkedList<Entry> bucket = buckets[bucketIndex(key)];
    if (bucket == null) return null;
    for (Entry entry : bucket) if (entry.key.equals(key)) return entry.value;
    return null;
  }

  public boolean containsKey(String key) {
    validateKey(key);
    LinkedList<Entry> bucket = buckets[bucketIndex(key)];
    if (bucket == null) return false;
    for (Entry entry : bucket) if (entry.key.equals(key)) return true;
    return false;
  }

  public boolean containsValue(int value) {
    for (LinkedList<Entry> bucket : buckets) {
      if (bucket != null) for (Entry entry : bucket) if (entry.value == value) return true;
    }
    return false;
  }

  public Integer remove(String key) {
    validateKey(key);
    int index = bucketIndex(key);
    LinkedList<Entry> bucket = buckets[index];
    if (bucket == null) throw new NoSuchElementException("Key not found");

    for (Entry entry : bucket) {
      if (entry.key.equals(key)) {
        bucket.remove(entry);
        size--;
        if (bucket.isEmpty()) buckets[index] = null;
        return entry.value;
      }
    }
    throw new NoSuchElementException("Key not found");
  }

  public void clear() {
    for (int i = 0; i < buckets.length; i++) buckets[i] = null;
    size = 0;
  }

  public int size() { return size; }
  public boolean isEmpty() { return size == 0; }
  public int capacity() { return buckets.length; }

  public List<String> keys() {
    List<String> keys = new ArrayList<>(size);
    for (LinkedList<Entry> bucket : buckets) {
      if (bucket != null) for (Entry entry : bucket) keys.add(entry.key);
    }
    return keys;
  }

  public List<Integer> values() {
    List<Integer> values = new ArrayList<>(size);
    for (LinkedList<Entry> bucket : buckets) {
      if (bucket != null) for (Entry entry : bucket) values.add(entry.value);
    }
    return values;
  }

  public double loadFactor() { return (double) size / buckets.length; }

  @SuppressWarnings("unchecked")
  private void rehash(int newCapacity) {
    LinkedList<Entry>[] oldBuckets = buckets;
    buckets = new LinkedList[newCapacity];
    size = 0;
    for (LinkedList<Entry> bucket : oldBuckets) {
      if (bucket != null) for (Entry entry : bucket) put(entry.key, entry.value);
    }
  }

  private int bucketIndex(String key) {
    return Math.floorMod(key.hashCode(), buckets.length);
  }

  private void validateKey(String key) {
    if (key == null) throw new NullPointerException("Key cannot be null");
  }

  public static void main(String[] args) {
    HashMapSeparateChaining map = new HashMapSeparateChaining(2);
    map.put("apple", 10);
    map.put("banana", 20);
    map.put("cherry", 30);
    System.out.println(map.keys());
    System.out.println("banana=" + map.get("banana") + ", load=" + map.loadFactor());
  }
}
