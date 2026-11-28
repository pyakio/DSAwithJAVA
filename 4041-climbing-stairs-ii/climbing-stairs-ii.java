class Solution {
    public int climbStairs(int n, int[] costs) {

        int oneBack = 0;
        int twoBack = 0;
        int threeBack = 0;

        for (int i = 1; i <= n; i++) {

            int current = oneBack + costs[i - 1] + 1;

            if (i >= 2) {
                current = Math.min(
                    current,
                    twoBack + costs[i - 1] + 4
                );
            }

            if (i >= 3) {
                current = Math.min(
                    current,
                    threeBack + costs[i - 1] + 9
                );
            }

            threeBack = twoBack;
            twoBack = oneBack;
            oneBack = current;
        }
        return oneBack;
    }
}
