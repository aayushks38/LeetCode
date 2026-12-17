class Solution {
    public int uniquePathsWithObstacles(int[][] g) {
        int rows = g.length;
        int cols = g[0].length;

        int[][] dp = new int[rows][cols];

        dp[0][0] = (g[0][0] == 0) ? 1 : 0;

        for (int i = 1; i < rows; i++) {
            if (g[i][0] == 0) {
                dp[i][0] = dp[i - 1][0];
            }
        }

        for (int i = 1; i < cols; i++) {
            if (g[0][i] == 0) {
                dp[0][i] = dp[0][i - 1];
            }
        }

        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < cols; j++) {
                if (g[i][j] == 1) {
                    dp[i][j] = 0;
                } else {
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
                }
            }
        }

        return dp[rows - 1][cols - 1];
    }
}