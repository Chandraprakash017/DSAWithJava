class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1]; // dp[n] = 0

        for (int i = n - 1; i >= 0; i--) {
            long sufCost = totalCost - prefCost[i];
            long shiftPenalty = (long) k * sufCost;
            long best = Long.MAX_VALUE;

            for (int r = i; r < n; r++) {
                long cur = prefNums[r + 1] * (prefCost[r + 1] - prefCost[i])
                         + shiftPenalty
                         + dp[r + 1];
                if (cur < best) {
                    best = cur;
                }
            }
            dp[i] = best;
        }

        return dp[0];
    }
}