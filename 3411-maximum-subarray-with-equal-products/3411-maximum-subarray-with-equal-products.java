class Solution {
    public int maxLength(int[] nums) {
        int n = nums.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            long prod = 1;
            long g = 0;
            long l = 1;

            for (int j = i; j < n; j++) {
                long x = nums[j];

                if (prod > Long.MAX_VALUE / x) {
                    break;
                }

                prod *= x;
                g = gcd(g, x);

                long common = gcd(l, x);
                l = (l / common) * x;

                if (prod == g * l) {
                    ans = Math.max(ans, j - i + 1);
                }
            }
        }
        return ans;
    }
    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}