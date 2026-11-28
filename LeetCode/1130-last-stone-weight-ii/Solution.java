class Solution {
     int[][] dp;
    public int lastStoneWeightII(int[] stones) {
        int totalSum = 0;
        for (int weight : stones) {
            totalSum += weight;
        }

        int halfCapacity = totalSum / 2;
        int n = stones.length;
        dp = new int[n][halfCapacity + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        int maxPileOne = solve(0, halfCapacity, stones);

        return totalSum - 2 * maxPileOne;
    }

    private int solve(int i, int capacity, int[] stones) {
     
        if (i == stones.length || capacity == 0) {
            return 0;
        }

        if (dp[i][capacity] != -1) {
            return dp[i][capacity];
        }

        int skip = solve(i + 1, capacity, stones);

        int take = 0;
        if (stones[i] <= capacity) {
            take = stones[i] + solve(i + 1, capacity - stones[i], stones);
        }

        dp[i][capacity] = Math.max(take, skip);
        return dp[i][capacity];
    }
}