package Queue.Implementation;
public class Deque {
  private final java.util.ArrayDeque<Integer> values=new java.util.ArrayDeque<>();
  public void addFirst(int v){ values.addFirst(v); } public void addLast(int v){ values.addLast(v); }
  public Integer removeFirst(){ return values.removeFirst(); } public Integer removeLast(){ return values.removeLast(); }
  public static void main(String[] args){ Deque d=new Deque(); d.addFirst(1); d.addLast(2); System.out.println(d.removeFirst()+" "+d.removeLast()); }
}
