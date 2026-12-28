package Graph.Implementation;
import java.util.*;

public class AdjacencyListGraph {
  private final Map<Integer,List<Integer>> adj=new HashMap<>();
  public void addVertex(int v){adj.putIfAbsent(v,new ArrayList<>());}
  public void addEdge(int u,int v){addVertex(u);addVertex(v);adj.get(u).add(v);}
  public void bfs(int start){Set<Integer> seen=new HashSet<>();java.util.ArrayDeque<Integer> q=new java.util.ArrayDeque<>();seen.add(start);q.offer(start);while(!q.isEmpty()){int v=q.poll();System.out.print(v+" ");for(int n:adj.getOrDefault(v,List.of()))if(seen.add(n))q.offer(n);}}
  public static void main(String[] args){AdjacencyListGraph g=new AdjacencyListGraph();g.addEdge(0,1);g.addEdge(0,2);g.addEdge(1,3);g.bfs(0);}
}
