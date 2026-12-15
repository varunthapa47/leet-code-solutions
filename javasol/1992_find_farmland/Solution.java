import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
  public int[][] findFarmland(int[][] land) {

    List<int[]> result = new ArrayList<>();

    for (int i = 0; i < land.length; i++) {
      for (int j = 0; j < land[0].length; j++) {
        if (land[i][j] == 1) {

          int[] rect = new int[] { i, j, i, j };
          dfs(land, i, j, rect);
          result.add(rect);
        }
      }
    }
    return result.toArray(new int[0][]);
  }

  private void dfs(int[][] land, int i, int j, int[] rect) {

    if (i < 0 || j < 0 || i >= land.length || j >= land[0].length || land[i][j] == 0) {
      return;
    }

    // mark visited
    land[i][j] = 0;

    rect[2] = Math.max(rect[2], i);
    rect[3] = Math.max(rect[3], j);

    dfs(land, i + 1, j, rect);
    dfs(land, i, j + 1, rect);

  }

  public static void main(String[] args) {

    Solution sol = new Solution();

    // int[][] land = new int[][] { { 1, 0, 0 }, { 0, 1, 1 }, { 0, 1, 1 } };
    int[][] land = new int[][] { { 1, 1 }, { 1, 1 } };

    int[][] result = sol.findFarmland(land);

    System.out.println(Arrays.deepToString(result));
  }

}
