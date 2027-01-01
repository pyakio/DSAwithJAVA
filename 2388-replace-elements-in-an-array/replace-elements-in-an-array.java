class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] index = new int[1000001];

        for (int i = 0; i < nums.length; i++) {
            index[nums[i]] = i + 1;
        }

        for (int[] op : operations) {
            int old = op[0];
            int newV = op[1];
            int idx = index[old] - 1;

            nums[idx] = newV;

            index[newV] = idx + 1;
            index[old] = 0;
        }
        return nums;
    }
}