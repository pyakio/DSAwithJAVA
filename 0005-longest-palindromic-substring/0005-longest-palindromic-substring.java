
class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();

        int[] odd = new int[n];
        int[] even = new int[n];

        int start = 0;
        int maxLen = 1;

        int l = 0, r = -1;

        for (int i = 0; i < n; i++) {
            int k = (i > r) ? 1
                    : Math.min(odd[l + r - i], r - i + 1);

            while (i - k >= 0 && i + k < n &&
                   s.charAt(i - k) == s.charAt(i + k)) {
                k++;
            }

            odd[i] = k;

            int len = 2 * k - 1;

            if (len > maxLen) {
                maxLen = len;
                start = i - k + 1;
            }

            if (i + k - 1 > r) {
                l = i - k + 1;
                r = i + k - 1;
            }
        }

        l = 0;
        r = -1;

        for (int i = 0; i < n; i++) {
            int k = (i > r) ? 0
                    : Math.min(even[l + r - i + 1], r - i + 1);

            while (i - k - 1 >= 0 && i + k < n &&
                   s.charAt(i - k - 1) == s.charAt(i + k)) {
                k++;
            }

            even[i] = k;

            int len = 2 * k;

            if (len > maxLen) {
                maxLen = len;
                start = i - k;
            }

            if (i + k - 1 > r) {
                l = i - k;
                r = i + k - 1;
            }
        }
        return s.substring(start, start + maxLen);
    }
}
