class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {

        int[] freq = new int[2001];
        
        for (int num : arr2) {
            freq[num + 1000]++;
        }

        int[] prefix = new int[2002];

        for (int i = 0; i < 2001; i++) {
            prefix[i + 1] = prefix[i] + freq[i];
        }

        int count = 0;

        for (int num : arr1) {

            int left = Math.max(-1000, num - d);
            int right = Math.min(1000, num + d);

            int found = prefix[right + 1001] - prefix[left + 1000];

            if (found == 0) {
                count++;
            }
        }
        return count;
    }
}