package Tree.Implementation;

/** 1-indexed Fenwick/Binary Indexed Tree for prefix sums and point updates. */
public class FenwickTree {
  private final int[] tree;
  private final int size;

  public FenwickTree(int[] values) {
    size = values.length;
    tree = new int[size + 1];
    for (int i = 0; i < size; i++) add(i, values[i]);
  }

  public void add(int index, int delta) {
    validateIndex(index);
    for (int i = index + 1; i <= size; i += i & -i) tree[i] += delta;
  }

  public int prefixSum(int index) {
    if (index < -1 || index >= size) throw new IndexOutOfBoundsException("Index out of bounds");
    int sum = 0;
    for (int i = index + 1; i > 0; i -= i & -i) sum += tree[i];
    return sum;
  }

  public int rangeSum(int left, int right) {
    if (left < 0 || right >= size || left > right) throw new IndexOutOfBoundsException("Invalid range");
    return left == 0 ? prefixSum(right) : prefixSum(right) - prefixSum(left - 1);
  }

  public int lowerBound(int target) {
    int index = 0;
    int accumulation = 0;
    int step = Integer.highestOneBit(size);
    while (step != 0) {
      int next = index + step;
      if (next <= size && accumulation + tree[next] < target) {
        index = next;
        accumulation += tree[next];
      }
      step >>= 1;
    }
    return index;
  }

  private void validateIndex(int index) {
    if (index < 0 || index >= size) throw new IndexOutOfBoundsException("Index out of bounds");
  }

  public static void main(String[] args) {
    FenwickTree tree = new FenwickTree(new int[]{1,3,5,7,9});
    System.out.println(tree.rangeSum(1,3));
    tree.add(1,10);
    System.out.println(tree.rangeSum(1,3));
  }
}
