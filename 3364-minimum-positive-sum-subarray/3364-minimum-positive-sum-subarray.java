class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int n = nums.size();
        int[] prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums.get(i);
        }

        int ans = Integer.MAX_VALUE;

        for (int end = l; end <= n; end++) {
            int start = Math.max(0, end - r);
            int maxStart = end - l;

            for (; start <= maxStart; start++) {
                int sum = prefix[end] - prefix[start];

                if (sum > 0 && sum < ans) {
                    ans = sum;

                    if (ans == 1) {
                        return 1;
                    }
                }
            }
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}