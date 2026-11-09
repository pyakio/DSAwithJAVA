
class Solution {
    public int minOperations(String s) {
        int n = s.length();

        char first = s.charAt(0);
        char min = first, max = first, prev = first;
        boolean sorted = true;

        for (int i = 1; i < n; i++) {
            char c = s.charAt(i);

            if (c < prev) sorted = false;
            prev = c;

            if (c < min) min = c;
            else if (c > max) max = c;
        }

        if (sorted) return 0;
        if (n == 2) return -1;

        char last = prev;

        if (first == min || last == max) return 1;

        if (first == max && last == min) {
            int minCount = 0, maxCount = 0;

            for (int i = 0; i < n; i++) {
                char c = s.charAt(i);

                if (c == min) minCount++;
                else if (c == max) maxCount++;
            }

            if (minCount == 1 && maxCount == 1) {
                return 3;
            }
        }
        return 2;
    }
}
