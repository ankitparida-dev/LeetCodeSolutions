
import java.util.Arrays;

class Solution {

    public int memorization(int i, int j1, int j2,
                            int[][] grid, int[][][] dp) {

        int m = grid.length;
        int n = grid[0].length;

        if (j1 < 0 || j1 >= n || j2 < 0 || j2 >= n) {
            return -1000000000;
        }

        if (i == m - 1) {
            if (j1 == j2) {
                return grid[i][j1];
            }

            return grid[i][j1] + grid[i][j2];
        }

        if (dp[i][j1][j2] != -1) {
            return dp[i][j1][j2];
        }

        int maxi = -1000000000;

        for (int dj1 = -1; dj1 <= 1; dj1++) {

            for (int dj2 = -1; dj2 <= 1; dj2++) {

                int value;

                if (j1 == j2) {
                    value = grid[i][j1];
                } else {
                    value = grid[i][j1] + grid[i][j2];
                }

                value += memorization(i + 1, j1 + dj1,
                        j2 + dj2, grid, dp);

                maxi = Math.max(maxi, value);
            }
        }

        return dp[i][j1][j2] = maxi;
    }


    public int cherryPickup(int[][] grid) {

        int n = grid[0].length;
        int m = grid.length;

        int[][][] dp = new int[m][n][n];

        // Initialize DP with -1
        for (int[][] row : dp) {
            for (int[] col : row) {
                Arrays.fill(col, -1);
            }
        }

        return memorization(0, 0, n - 1, grid, dp);
    }
}
