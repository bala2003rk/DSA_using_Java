package Queue.Implementation;
public class PriorityQueue {
  private final java.util.PriorityQueue<Integer> values=new java.util.PriorityQueue<>();
  public void offer(int v){ values.offer(v); } public Integer poll(){ return values.poll(); } public Integer peek(){ return values.peek(); }
  public static void main(String[] args){ PriorityQueue q=new PriorityQueue(); q.offer(20); q.offer(10); System.out.println(q.peek()); }
}
