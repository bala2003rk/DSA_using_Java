package Stack.Implementation;

public class ArrayStack {
  private final int[] values;
  private int top = -1;
  public ArrayStack(int capacity){ values = new int[capacity]; }
  public void push(int value){ if(top == values.length-1) throw new RuntimeException("Stack overflow"); values[++top]=value; }
  public int pop(){ if(isEmpty()) throw new RuntimeException("Stack underflow"); return values[top--]; }
  public int peek(){ if(isEmpty()) throw new RuntimeException("Stack is empty"); return values[top]; }
  public boolean isEmpty(){ return top == -1; }
  public static void main(String[] args){ ArrayStack s=new ArrayStack(5); s.push(10); s.push(20); System.out.println(s.peek()); s.pop(); }
}
