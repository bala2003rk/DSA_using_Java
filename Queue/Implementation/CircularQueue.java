package Queue.Implementation;
public class CircularQueue extends ArrayQueue {
  public CircularQueue(int capacity){ super(capacity); }
  public static void main(String[] args){ CircularQueue q=new CircularQueue(5); q.offer(1); q.offer(2); System.out.println(q.peek()); }
}
