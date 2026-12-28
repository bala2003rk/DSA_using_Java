package Tree.Implementation;

/** Iterative segment tree supporting range sum and point update. */
public class SegmentTree {
  private final int[] tree;
  private final int size;

  public SegmentTree(int[] values) {
    if (values.length == 0) throw new IllegalArgumentException("Array cannot be empty");
    int power = 1;
    while (power < values.length) power *= 2;
    size = power;
    tree = new int[size * 2];
    for (int i = 0; i < values.length; i++) tree[size + i] = values[i];
    for (int i = size - 1; i > 0; i--) tree[i] = tree[i * 2] + tree[i * 2 + 1];
  }

  public void update(int index, int value) {
    validateIndex(index);
    int position = size + index;
    tree[position] = value;
    for (position /= 2; position > 0; position /= 2) tree[position] = tree[position * 2] + tree[position * 2 + 1];
  }

  public int rangeSum(int left, int right) {
    if (left < 0 || right >= size || left > right) throw new IndexOutOfBoundsException("Invalid range");
    int sum = 0;
    for (left += size, right += size + 1; left < right; left /= 2, right /= 2) {
      if ((left & 1) == 1) sum += tree[left++];
      if ((right & 1) == 1) sum += tree[--right];
    }
    return sum;
  }

  private void validateIndex(int index) {
    if (index < 0 || index >= size) throw new IndexOutOfBoundsException("Index out of bounds");
  }

  public static void main(String[] args) {
    SegmentTree tree = new SegmentTree(new int[]{1,3,5,7,9,11});
    System.out.println(tree.rangeSum(1,3));
    tree.update(1,10);
    System.out.println(tree.rangeSum(1,3));
  }
}
