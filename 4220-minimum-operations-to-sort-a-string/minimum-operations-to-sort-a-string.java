
class Solution {
    public int minOperations(String s) {
        int n = s.length();

        char min = 'z', max = 'a';
        int minFreq = 0, maxFreq = 0;
        boolean sorted = true;

        char prev = s.charAt(0);

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);

            if (i > 0 && prev > c) {
                sorted = false;
            }
            prev = c;

            if (c < min) {
                min = c;
                minFreq = 1;
            } else if (c == min) {
                minFreq++;
            }

            if (c > max) {
                max = c;
                maxFreq = 1;
            } else if (c == max) {
                maxFreq++;
            }
        }

        if (sorted) return 0;
        if (n == 2) return -1;

        char first = s.charAt(0);
        char last = s.charAt(n - 1);

        if (first == min || last == max) return 1;

        if (first == max && last == min &&
            minFreq == 1 && maxFreq == 1) {
            return 3;
        }

        return 2;
    }
}
