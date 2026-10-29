class Solution {
    public int minCost(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        final int MAX_XOR = 1024;

        int rows = Math.max(m, n);
        int cols = Math.min(m, n);
        boolean transpose = m < n;

        boolean[][] dp = new boolean[cols][MAX_XOR];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                int value = transpose ? grid[j][i] : grid[i][j];

                if (i == 0 && j == 0) {
                    dp[j][value] = true;
                    continue;
                }

                boolean[] up = dp[j];
                boolean[] left = j > 0 ? dp[j - 1] : null;

                boolean[] current = new boolean[MAX_XOR];

                for (int x = 0; x < MAX_XOR; x++) {
                    if (up[x] || (left != null && left[x])) {
                        current[x ^ value] = true;
                    }
                }
                dp[j] = current;
            }
        }

        for (int x = 0; x < MAX_XOR; x++) {
            if (dp[cols - 1][x]) {
                return x;
            }
        }
        return -1;
    }
}
