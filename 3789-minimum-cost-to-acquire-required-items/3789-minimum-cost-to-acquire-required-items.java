class Solution {
    public long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        if (costBoth >= cost1 + cost2)
            return (long) need1 * cost1 + (long) need2 * cost2;

        long common = Math.min(need1, need2);
        long extra = Math.abs((long) need1 - need2);

        return common * costBoth +
               extra * Math.min(costBoth, need1 > need2 ? cost1 : cost2);
    }
}