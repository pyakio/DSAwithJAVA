class Solution {
    public int minOperations(String s) {
        int n = s.length();

        boolean sorted = true;
        for (int i = 1; i < n; i++) {
            if (s.charAt(i - 1) > s.charAt(i)) {
                sorted = false;
                break;
            }
        }

        if (sorted) {
            return 0;
        }

        if (n == 2) {
            return -1;
        }

        char min_char = s.charAt(0);
        char max_char = s.charAt(0);

        for (int i = 1; i < n; i++) {
            min_char = (char) Math.min(min_char, s.charAt(i));
            max_char = (char) Math.max(max_char, s.charAt(i));
        }

        if (s.charAt(0) == min_char || s.charAt(n - 1) == max_char) {
            return 1;
        }

        char max_mid = s.charAt(1);
        char min_mid = s.charAt(1);

        for (int i = 2; i < n - 1; i++) {
            max_mid = (char) Math.max(max_mid, s.charAt(i));
            min_mid = (char) Math.min(min_mid, s.charAt(i));
        }

        if (s.charAt(0) > max_mid && s.charAt(n - 1) < min_mid) {
            return 3;
        }

        return 2;
    }
}