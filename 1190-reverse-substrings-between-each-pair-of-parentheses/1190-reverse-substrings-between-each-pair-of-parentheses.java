class Solution {
    public String reverseParentheses(String s) {
        int n = s.length();

        Stack<Integer> openBracketIdx = new Stack<>();
        int[] akio = new int[n];

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '(') {
                openBracketIdx.push(i);
            } else if (s.charAt(i) == ')') {
                int j = openBracketIdx.peek();
                openBracketIdx.pop();
                akio[i] = j;
                akio[j] = i;
            }
        }
        StringBuilder result = new StringBuilder();
        int flag = 1;
        for (int i = 0; i < n; i += flag) {
            if (s.charAt(i) == '(' || s.charAt(i) == ')') {
                i = akio[i];
                flag = -flag;
            } else {
                result.append(s.charAt(i));
            }
        }
        return result.toString();
    }
}