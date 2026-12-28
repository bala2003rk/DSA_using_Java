package Graph.Implementation;

/** DSU/Union-Find with union-by-size and path compression. */
public class DisjointSetUnion {
  private final int[] parent;
  private final int[] size;
  private int components;

  public DisjointSetUnion(int size) {
    if (size < 0) throw new IllegalArgumentException("Size cannot be negative");
    parent = new int[size];
    this.size = new int[size];
    components = size;
    for (int i = 0; i < size; i++) {
      parent[i] = i;
      this.size[i] = 1;
    }
  }

  public int find(int element) {
    validate(element);
    if (parent[element] != element) parent[element] = find(parent[element]);
    return parent[element];
  }

  public boolean union(int a, int b) {
    int rootA = find(a);
    int rootB = find(b);
    if (rootA == rootB) return false;
    if (size[rootA] < size[rootB]) {
      int temporary = rootA;
      rootA = rootB;
      rootB = temporary;
    }
    parent[rootB] = rootA;
    size[rootA] += size[rootB];
    components--;
    return true;
  }

  public boolean connected(int a, int b) { return find(a) == find(b); }
  public int componentCount() { return components; }
  public int componentSize(int element) { return size[find(element)]; }

  private void validate(int element) {
    if (element < 0 || element >= parent.length) throw new IndexOutOfBoundsException("Invalid element");
  }

  public static void main(String[] args) {
    DisjointSetUnion dsu = new DisjointSetUnion(5);
    dsu.union(0,1); dsu.union(1,2);
    System.out.println(dsu.connected(0,2) + " " + dsu.componentCount());
  }
}
