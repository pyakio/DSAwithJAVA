class Solution {
    public String replaceDigits(String s) {
        char[] result = new char[s.length()];

        for (int i = 0; i < s.length(); i++) {
            if (i % 2 == 0) {
                result[i] = s.charAt(i);
            } else {
                result[i] = (char) (s.charAt(i - 1) + s.charAt(i) - '0');
            }
        }
        return new String(result);
    }
}