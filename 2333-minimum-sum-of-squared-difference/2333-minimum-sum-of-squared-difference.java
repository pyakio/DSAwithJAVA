class Solution {
    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        int n = nums1.length;
        int maxDiff = 0;
    
        int[] count = new int[100005];
        long totalDiff = 0;
  
        for (int i = 0; i < n; i++) {
            int d = Math.abs(nums1[i] - nums2[i]);
            count[d]++;
            maxDiff = Math.max(maxDiff, d);
            totalDiff += d;
        }
        
        long k = (long) k1 + k2;
        
        if (totalDiff <= k) {
            return 0;
        }
   
        for (int i = maxDiff; i > 0; i--) {
            if (count[i] > 0) {
                if (k >= count[i]) {
                    k -= count[i];
                    count[i - 1] += count[i];
                    count[i] = 0;
                } else {
                    count[i] -= k;
                    count[i - 1] += (int) k;
                    k = 0;
                    break;
                }
            }
        }
        
        long result = 0;
        for (int i = 1; i <= maxDiff; i++) {
            if (count[i] > 0) {
                result += (long) count[i] * i * i;
            }
        }
        return result;
    }
}