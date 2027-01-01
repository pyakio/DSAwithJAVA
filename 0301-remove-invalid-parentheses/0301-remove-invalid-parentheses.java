class Solution {

    private int maxLen = 0;
    private Set<String> st = new HashSet<>();

    private void solve(String s, int i, StringBuilder curr, int count) {
        if (count < 0) return;

        if (i == s.length()) {
            if (count == 0) {
                if (curr.length() > maxLen) {
                    maxLen = curr.length();
                    st.clear();
                }

                if (curr.length() == maxLen) {
                    st.add(curr.toString());
                }
            }
            return;
        }

        char ch = s.charAt(i);

        if (ch != '(' && ch != ')') {
            curr.append(ch);
            solve(s, i + 1, curr, count);
            curr.deleteCharAt(curr.length() - 1);
            return;
        }

        curr.append(ch);

        if (ch == '(') {
            solve(s, i + 1, curr, count + 1);
        } else {
            solve(s, i + 1, curr, count - 1);
        }

        curr.deleteCharAt(curr.length() - 1);

        solve(s, i + 1, curr, count);
    }
    public List<String> removeInvalidParentheses(String s) {
        maxLen = 0;
        st.clear();
        solve(s, 0, new StringBuilder(), 0);
        return new ArrayList<>(st);
    }
}