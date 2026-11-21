class Solution {
    public int minMoves(int[] nums) {
        int[] freq = new int[101];
        int max = 0;

        for (int num : nums) {
            freq[num]++;
            max = Math.max(max, num);
        }

        int moves = 0;

        for (int i = 1; i <= max; i++) {
            moves += (max - i) * freq[i];
        }

        return moves;
    }
}
