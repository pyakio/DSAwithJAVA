
class Solution {
    public int minOperations(String s) {
        int n = s.length();

        char minChar = 'z';
        char maxChar = 'a';

        int minCount = 0;
        int maxCount = 0;

        boolean sorted = true;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (i > 0 && s.charAt(i - 1) > ch) {
                sorted = false;
            }
            if (ch < minChar) {
                minChar = ch;
                minCount = 1;
            } else if (ch == minChar) {
                minCount++;
            }
            if (ch > maxChar) {
                maxChar = ch;
                maxCount = 1;
            } else if (ch == maxChar) {
                maxCount++;
            }
        }
        if (sorted) return 0;

        if (n == 2) return -1;

        char first = s.charAt(0);
        char last = s.charAt(n - 1);

        if (first == minChar || last == maxChar) {
            return 1;
        }

        if (first == maxChar && last == minChar &&
            minCount == 1 && maxCount == 1) {
            return 3;
        }
        return 2;
    }
}
