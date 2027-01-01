class Solution {
    private int m, n;
    private Boolean[][][] dp;

    private boolean solve(int i, int j, int openCount, char[][] grid) {
        openCount += grid[i][j] == '(' ? 1 : -1;
        if (openCount < 0) return false;
        int remaining = (m - 1 - i) + (n - 1 - j);
        if (openCount > remaining) return false;
        if (i == m - 1 && j == n - 1) return openCount == 0;
        if (dp[i][j][openCount] != null) return dp[i][j][openCount];

        boolean result = false;
        if (i + 1 < m) result = solve(i + 1, j, openCount, grid);
        if (!result && j + 1 < n) result = solve(i, j + 1, openCount, grid);

        return dp[i][j][openCount] = result;
    }

    public boolean hasValidPath(char[][] grid) {
        m = grid.length;
        n = grid[0].length;
        if ((m + n - 1) % 2 == 1) return false;
        if (grid[0][0] == ')' || grid[m - 1][n - 1] == '(') return false;
        dp = new Boolean[m][n][m + n];
        return solve(0, 0, 0, grid);
    }
}