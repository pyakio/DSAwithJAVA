class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        char[] arr = new char[2 * n + 1];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = (i % 2 == 0) ? '#' : s.charAt(i / 2);
        }

        int[] p = new int[arr.length];
        int center = 0, right = 0;
        int maxLen = 0, maxCenter = 0;

        for (int i = 0; i < arr.length; i++) {
            int mirror = 2 * center - i;

            if (i < right) {
                p[i] = Math.min(right - i, p[mirror]);
            }
            while (i + p[i] + 1 < arr.length &&
                   i - p[i] - 1 >= 0 &&
                   arr[i + p[i] + 1] == arr[i - p[i] - 1]) {
                p[i]++;
            }
            if (i + p[i] > right) {
                center = i;
                right = i + p[i];
            }
            if (p[i] > maxLen) {
                maxLen = p[i];
                maxCenter = i;
            }
        }
        int start = (maxCenter - maxLen) / 2;
        return s.substring(start, start + maxLen);
    }
}