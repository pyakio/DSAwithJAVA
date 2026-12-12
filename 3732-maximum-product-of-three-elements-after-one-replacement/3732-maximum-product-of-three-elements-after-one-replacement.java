class Solution {
    public long maxProduct(int[] nums) {
        long firstMax = 0;
        long secondMax = 0;

        for (int num : nums) {
            long val = Math.abs((long) num);

            if (val > firstMax) {
                secondMax = firstMax;
                firstMax = val;
            } else if (val > secondMax) {
                secondMax = val;
            }
        }
        return firstMax * secondMax * 100_000L;
    }
}
