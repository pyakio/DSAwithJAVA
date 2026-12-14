class Solution {
    public String replaceDigits(String s) {
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                char prev = ans.charAt(i - 1);
                ans.append((char) (prev + (ch - '0')));
            } else {
                ans.append(ch);
            }
        }
        return ans.toString();
    }
}