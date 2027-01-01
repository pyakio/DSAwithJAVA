
class Solution {
    public String maxSumOfSquares(int num, int sum) {
        if (sum > num * 9) {
            return "";
        }
        StringBuilder result = new StringBuilder(num);

        for (int i = 0; i < num; i++) {
            int digit = Math.min(9, sum);
            result.append((char) ('0' + digit));
            sum -= digit;
        }
        return result.toString();
    }
}
