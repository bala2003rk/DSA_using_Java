package Graph.Important_Problems;


/**
 * 15. Number of Islands
 * Interview focus: understand the invariant, edge cases, and complexity.
 */
public class P15 {

  static int islands(char[][] g) {
    int n = 0;
    for (int i = 0; i < g.length; i++) for (
      int j = 0;
      j < g[i].length;
      j++
    ) if (g[i][j] == '1') {
      n++;
      fill(g, i, j);
    }
    return n;
  }

  static void fill(char[][] g, int i, int j) {
    if (
      i < 0 || j < 0 || i >= g.length || j >= g[i].length || g[i][j] != '1'
    ) return;
    g[i][j] = '0';
    fill(g, i + 1, j);
    fill(g, i - 1, j);
    fill(g, i, j + 1);
    fill(g, i, j - 1);
  }

  static void run() {
    char[][] g = {
      { '1', '1', '0' },
      { '0', '1', '0' },
      { '0', '0', '1' },
    };
    System.out.println(islands(g));
  }

  public static void main(String[] args) {
    run();
  }
}
