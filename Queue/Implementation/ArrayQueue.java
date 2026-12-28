package Queue.Implementation;
public class ArrayQueue {
  private final int[] values; private int front=0,size;
  public ArrayQueue(int capacity){ values=new int[capacity]; }
  public void offer(int value){ if(size==values.length) throw new RuntimeException("Queue overflow"); values[(front+size)%values.length]=value; size++; }
  public int poll(){ if(isEmpty()) throw new RuntimeException("Queue underflow"); int value=values[front]; front=(front+1)%values.length; size--; return value; }
  public int peek(){ if(isEmpty()) throw new RuntimeException("Queue is empty"); return values[front]; }
  public boolean isEmpty(){ return size==0; }
  public static void main(String[] args){ ArrayQueue q=new ArrayQueue(5); q.offer(10); q.offer(20); System.out.println(q.peek()); }
}
