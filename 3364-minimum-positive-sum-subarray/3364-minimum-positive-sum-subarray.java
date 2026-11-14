class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int n = nums.size();
        int[] prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums.get(i);
        }

        TreeMap<Integer, Integer> map = new TreeMap<>();

        int ans = Integer.MAX_VALUE;

        for (int end = l; end <= n; end++) {

            int addIndex = end - l;
            map.merge(prefix[addIndex], 1, Integer::sum);

            int removeIndex = end - r - 1;

            if (removeIndex >= 0) {
                int value = prefix[removeIndex];
                int count = map.get(value);

                if (count == 1) {
                    map.remove(value);
                } else {
                    map.put(value, count - 1);
                }
            }

            Integer smaller = map.lowerKey(prefix[end]);

            if (smaller != null) {
                int sum = prefix[end] - smaller;
                ans = Math.min(ans, sum);
            }
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
