class Solution {

    private boolean isRotationPossible(int[] vec1, int[] vec2) {
        int n = vec2.length;
        int[] text = new int[2 * n];

        for (int i = 0; i < n; i++) {
            text[i] = vec2[i];
            text[i + n] = vec2[i];
        }

        return KMPSearch(vec1, text);
    }

    private boolean KMPSearch(int[] pattern, int[] text) {
        int m = pattern.length;
        int n = text.length;
        int[] lps = new int[m];
        int len = 0;
        int i = 1;

        while (i < m) {
            if (pattern[i] == pattern[len]) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        i = 0;
        int j = 0;

        while (i < n) {
            if (text[i] == pattern[j]) {
                i++;
                j++;

                if (j == m) {
                    return true;
                }
            } else {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return false;
    }

    public int sortableIntegers(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        int result = 0;

        for (int k = 1; k <= n; k++) {
            if (n % k != 0) {
                continue;
            }

            boolean valid = true;

            for (int start = 0; start < n; start += k) {
                int[] vec1 = Arrays.copyOfRange(nums, start, start + k);
                int[] vec2 = Arrays.copyOfRange(sorted, start, start + k);

                if (!isRotationPossible(vec1, vec2)) {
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