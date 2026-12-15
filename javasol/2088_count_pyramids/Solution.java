class Solution {
  public int countPyramids(int[][] grid) {

    int m = grid.length;
    int n = grid[0].length;

    int[][] dp = new int[m][n];
    int ans = 0;
    for (int i = m - 1; i >= 0; i--) {

      for (int j = 0; j < n; j++) {

        if (grid[i][j] == 1) {

          if (i == m - 1 || j == 0 || j == n - 1) {
            dp[i][j] = 1;
          } else {

            dp[i][j] = 1 + Math.min(dp[i + 1][j - 1], Math.min(dp[i + 1][j], dp[i + 1][j + 1]));
          }

          ans += dp[i][j] - 1;

        }
      }
    }

    // for inverse pyramid
    for (int i = 0; i < m; i++) {
      for (int j = 0; j < n; j++) {

        if (grid[i][j] == 1) {

          if (i == 0 || j == 0 || j == n - 1) {
            dp[i][j] = 1;
          } else {
            dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i - 1][j + 1]));
          }

          ans += dp[i][j] - 1;
        }
      }
    }

    return ans;

  }

  public static void main(String[] args) {

    Solution sol = new Solution();
    // int[][] grid = new int[][] { { 0, 1, 1, 0 }, { 1, 1, 1, 1 } };
    // int[][] grid = new int[][] { { 1, 1, 1 }, { 1, 1, 1 } };
    int[][] grid = new int[][] { { 1, 1, 1, 1, 0 }, { 1, 1, 1, 1, 1 }, { 1, 1, 1, 1, 1 }, { 0, 1, 0, 0, 1 } };
    int result = sol.countPyramids(grid);
    System.out.println(result);

  }
}
