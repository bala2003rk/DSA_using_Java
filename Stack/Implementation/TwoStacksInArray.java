package Stack.Implementation;

/** Two stacks that share one fixed array and grow toward the center. */
public class TwoStacksInArray {
  private final int[] values;
  private int top1;
  private int top2;

  public TwoStacksInArray(int capacity) {
    if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
    values = new int[capacity];
    top1 = -1;
    top2 = capacity;
  }

  public void push1(int value) {
    if (top1 + 1 == top2) throw new RuntimeException("Stack space overflow");
    values[++top1] = value;
  }

  public void push2(int value) {
    if (top1 + 1 == top2) throw new RuntimeException("Stack space overflow");
    values[--top2] = value;
  }

  public int pop1() {
    if (top1 == -1) throw new RuntimeException("Stack 1 is empty");
    return values[top1--];
  }

  public int pop2() {
    if (top2 == values.length) throw new RuntimeException("Stack 2 is empty");
    return values[top2++];
  }

  public int size1() { return top1 + 1; }
  public int size2() { return values.length - top2; }
  public boolean isEmpty1() { return top1 == -1; }
  public boolean isEmpty2() { return top2 == values.length; }

  public static void main(String[] args) {
    TwoStacksInArray stacks = new TwoStacksInArray(5);
    stacks.push1(10); stacks.push1(20); stacks.push2(30); stacks.push2(40);
    System.out.println(stacks.pop1() + " " + stacks.pop2());
  }
}
