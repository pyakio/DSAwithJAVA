class Solution {
    public String resultingString(String s) {
        char[] arr = s.toCharArray();
        int top = 0;

        for (int i = 0; i < arr.length; i++) {
            char curr = arr[i];

            if (top > 0 && isAdjacent(arr[top - 1], curr)) {
                top--;
            } else {
                arr[top++] = curr;
            }
        }

        return new String(arr, 0, top);
    }

    private boolean isAdjacent(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}
