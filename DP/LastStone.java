package DP;

public class LastStone {
    public static int lastStoneWeightII(int[] stones) {

        // Calculate the total sum of all stones
        int sum = 0;
        for (int num : stones) {
            sum += num;
        }

        int n = stones.length;

        // dp[i][sum] represents whether subset sum 'sum'
        // is achievable using the first i stones
        boolean[][] dp = new boolean[n + 1][sum + 1];

        // Sum 0 is always achievable using an empty subset
        dp[0][0] = true;

        // Fill the DP table
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j <= sum; j++) {

                // Exclude the current stone
                dp[i][j] = dp[i - 1][j];

                // Include the current stone if j >= stone weight
                if (j >= stones[i - 1]) {
                    dp[i][j] = dp[i][j]
                            || dp[i - 1][j - stones[i - 1]];
                }
            }
        }

        // Find the minimum difference between two subsets
        int minDiff = Integer.MAX_VALUE;

        // Only check subset sums up to total/2
        for (int i = 0; i <= sum / 2; i++) {

            // If this subset sum is achievable
            if (dp[n][i]) {

                // Calculate difference between the two subsets
                minDiff = Math.min(minDiff,
                        Math.abs((sum - i) - i));
            }
        }

        return minDiff;
    }
    public static void main(String[] args) {
        int[] stones = {2, 7, 4, 1, 8, 1};
        int result = lastStoneWeightII(stones);
        System.out.println(result);
    }
}
