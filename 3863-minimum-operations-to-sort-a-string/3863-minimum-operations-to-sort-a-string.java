class Solution {
    public int minOperations(String s) {
        int n = s.length();
        int[] freq = new int[26];
        boolean sorted = true;

        for (int i = 0; i < n; i++) {
            freq[s.charAt(i) - 'a']++;

            if (i > 0 && s.charAt(i - 1) > s.charAt(i)) {
                sorted = false;
            }
        }

        if (sorted) return 0;
        if (n == 2) return -1;

        int min = 0;
        int max = 25;

        while (freq[min] == 0) min++;
        while (freq[max] == 0) max--;

        char first = s.charAt(0);
        char last = s.charAt(n - 1);

        if (first == (char) ('a' + min) ||
            last == (char) ('a' + max)) {
            return 1;
        }

        if (first == (char) ('a' + max) &&
            last == (char) ('a' + min) &&
            freq[max] == 1 &&
            freq[min] == 1) {
            return 3;
        }

        return 2;
    }
}
