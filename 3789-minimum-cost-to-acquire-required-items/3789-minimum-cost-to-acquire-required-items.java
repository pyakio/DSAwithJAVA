class Solution {
    public long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        long common = Math.min(need1, need2);
        long extra = Math.abs((long) need1 - need2);

        long commonCost = Math.min(costBoth, cost1 + (long) cost2);
        long extraCost = Math.min(costBoth, need1 > need2 ? cost1 : cost2);

        return common * commonCost + extra * extraCost;
    }
}