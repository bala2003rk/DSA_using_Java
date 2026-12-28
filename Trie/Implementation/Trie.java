package Trie.Implementation;

public class Trie {
  private static class Node{Node[] children=new Node[26];boolean end;}
  private final Node root=new Node();
  public void insert(String word){Node n=root;for(char c:word.toCharArray()){int i=c-'a';if(n.children[i]==null)n.children[i]=new Node();n=n.children[i];}n.end=true;}
  public boolean search(String word){Node n=root;for(char c:word.toCharArray()){n=n.children[c-'a'];if(n==null)return false;}return n.end;}
  public boolean startsWith(String prefix){Node n=root;for(char c:prefix.toCharArray()){n=n.children[c-'a'];if(n==null)return false;}return true;}
  public static void main(String[] args){Trie t=new Trie();t.insert("cat");t.insert("car");System.out.println(t.search("cat")+" "+t.startsWith("ca")); }
}
