package Queue.Implementation;

/** Fixed-capacity circular queue with explicit wrap-around behavior. */
public class CircularQueue {
  private final int[] values;
  private int front = -1;
  private int rear = -1;

  public CircularQueue(int capacity) {
    if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
    values = new int[capacity];
  }

  public boolean offer(int value) {
    if (isFull()) return false;
    rear = isEmpty() ? 0 : (rear + 1) % values.length;
    if (isEmpty()) front = 0;
    values[rear] = value;
    return true;
  }

  public Integer poll() {
    if (isEmpty()) return null;
    int value = values[front];
    if (front == rear) front = rear = -1;
    else front = (front + 1) % values.length;
    return value;
  }

  public Integer peek() { return isEmpty() ? null : values[front]; }
  public boolean isEmpty() { return front == -1; }
  public boolean isFull() { return (rear + 1) % values.length == front; }
  public int size() {
    if (isEmpty()) return 0;
    return (rear >= front) ? rear - front + 1 : values.length - front + rear + 1;
  }

  public boolean contains(int value) {
    if (isEmpty()) return false;
    for (int i = 0, index = front; i < size(); i++, index = (index + 1) % values.length) {
      if (values[index] == value) return true;
    }
    return false;
  }

  public void clear() { front = rear = -1; }

  public void display() {
    if (isEmpty()) { System.out.println(); return; }
    for (int i = 0, index = front; i < size(); i++, index = (index + 1) % values.length) {
      System.out.print(values[index] + " ");
    }
    System.out.println();
  }

  public static void main(String[] args) {
    CircularQueue queue = new CircularQueue(5);
    queue.offer(10); queue.offer(20); queue.offer(30);
    queue.poll();
    queue.offer(40); queue.offer(50);
    queue.display();
  }
}
