
import java.util.Arrays;

class Solution {

    int[][] dp;

    public int maxMoves(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        dp = new int[m][n];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        int ans = 0;

        for (int i = 0; i < m; i++) {
            ans = Math.max(ans, dfs(i, 0, grid));
        }

        return ans;
    }

    public int dfs(int i, int j, int[][] grid) {

        if (j == grid[0].length - 1)
            return 0;

        // Already calculated
        if (dp[i][j] != -1)
            return dp[i][j];

        int ans = 0;

        // Right
        if (grid[i][j + 1] > grid[i][j])
            ans = Math.max(ans, 1 + dfs(i, j + 1, grid));

        // Right Up
        if (i > 0 && grid[i - 1][j + 1] > grid[i][j])
            ans = Math.max(ans, 1 + dfs(i - 1, j + 1, grid));

        // Right Down
        if (i < grid.length - 1 &&
            grid[i + 1][j + 1] > grid[i][j])
            ans = Math.max(ans, 1 + dfs(i + 1, j + 1, grid));

        // Store result
        return dp[i][j] = ans;
    }
}
