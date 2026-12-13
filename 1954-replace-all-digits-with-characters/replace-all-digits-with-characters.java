class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);

        for(int i = 1; i < s.length(); i += 2){
            int idx = s.charAt(i) - '0';
            char ch = s.charAt(i - 1);

            char toReplace = shift(ch, idx);
            sb.setCharAt(i, toReplace);
        }

        return sb.toString();
    }
    public char shift(char ch, int idx){
        return (char) (ch + idx);
    }
}