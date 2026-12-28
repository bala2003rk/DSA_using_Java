package Stack.Implementation;

public class LinkedStack {
  private static class Node { int value; Node next; Node(int value){this.value=value;} }
  private Node top;
  public void push(int value){ Node node=new Node(value); node.next=top; top=node; }
  public int pop(){ if(isEmpty()) throw new RuntimeException("Stack underflow"); int value=top.value; top=top.next; return value; }
  public int peek(){ if(isEmpty()) throw new RuntimeException("Stack is empty"); return top.value; }
  public boolean isEmpty(){ return top == null; }
  public static void main(String[] args){ LinkedStack s=new LinkedStack(); s.push(10); s.push(20); System.out.println(s.peek()); }
}
