import java.util.Arrays;

class Solution {
    public int sortableIntegers(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        int levels = 32 - Integer.numberOfLeadingZeros(n);
        int[][] minTable = new int[levels][n];
        int[][] maxTable = new int[levels][n];

        System.arraycopy(nums, 0, minTable[0], 0, n);
        System.arraycopy(nums, 0, maxTable[0], 0, n);

        for (int j = 1; j < levels; j++) {
            int len = 1 << j;
            int half = len >> 1;

            for (int i = 0; i + len <= n; i++) {
                minTable[j][i] = Math.min(
                    minTable[j - 1][i],
                    minTable[j - 1][i + half]
                );
                maxTable[j][i] = Math.max(
                    maxTable[j - 1][i],
                    maxTable[j - 1][i + half]
                );
            }
        }
        int[] desc = new int[n];

        for (int i = 1; i < n; i++) {
            desc[i] = desc[i - 1]
                    + (nums[i - 1] > nums[i] ? 1 : 0);
        }
        int result = 0;
        for (int k = 1; k <= n; k++) {
            if (n % k != 0) {
                continue;
            }
            int p = 31 - Integer.numberOfLeadingZeros(k);
            int len = 1 << p;
            boolean valid = true;

            for (int start = 0; start < n; start += k) {
                int end = start + k;
                int right = end - len;

                int minVal = Math.min(
                    minTable[p][start],
                    minTable[p][right]
                );
                int maxVal = Math.max(
                    maxTable[p][start],
                    maxTable[p][right]
                );
                if (minVal < sorted[start]
                        || maxVal > sorted[end - 1]) {
                    valid = false;
                    break;
                }
                int descents = desc[end - 1] - desc[start];
                if (nums[end - 1] > nums[start]) {
                    descents++;
                }
                if (descents > 1) {
                    valid = false;
                    break;
                }
            }
            if (valid) {
                result += k;
            }
        }
        return result;
    }
}