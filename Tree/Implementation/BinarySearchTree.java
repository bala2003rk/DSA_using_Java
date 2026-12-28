package Tree.Implementation;

public class BinarySearchTree {
  private static class Node{ int value; Node left,right; Node(int v){value=v;} }
  private Node root;
  public void insert(int v){root=insert(root,v);}
  private Node insert(Node n,int v){if(n==null)return new Node(v);if(v<n.value)n.left=insert(n.left,v);else if(v>n.value)n.right=insert(n.right,v);return n;}
  public boolean search(int v){Node n=root;while(n!=null){if(v==n.value)return true;n=v<n.value?n.left:n.right;}return false;}
  public void inorder(){inorder(root);System.out.println();}
  private void inorder(Node n){if(n==null)return;inorder(n.left);System.out.print(n.value+" ");inorder(n.right);}
  public static void main(String[] args){BinarySearchTree t=new BinarySearchTree();t.insert(10);t.insert(5);t.insert(15);t.inorder();System.out.println(t.search(5));}
}
