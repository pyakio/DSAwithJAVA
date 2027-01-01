class Solution {
    public int minInsertions(String s) {
        int n = s.length();
        int result = 0;
        int count = 0;
        int i = 0;

        while (i < n) {
            if (s.charAt(i) == '(') {
                count++;
                i++;
            } else {
                if (i + 1 < n && s.charAt(i + 1) == ')') {
                    if (count > 0) {
                        count--;
                    } else {
                        result++;
                    }
                    i += 2;
                } else {
                    result++;
                    if (count > 0) {
                        count--;
                    } else {
                        result++;
                    }
                    i++;
                }
            }
        }
        return result + count*2;
    }
}