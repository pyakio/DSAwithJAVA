class Solution {
    public long maxProduct(int[] nums) {
        long[] arr = new long[nums.length];

        for (int i = 0; i < nums.length; i++) {
            arr[i] = Math.abs((long) nums[i]);
        }

        Arrays.sort(arr);

        int n = arr.length;

        return arr[n - 1] * arr[n - 2] * 100_000L;
    }
}