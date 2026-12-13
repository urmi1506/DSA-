package DP;

public class TargetSum {
    public static int findTargetSumWays(int[] nums, int target) {
       int n =nums.length;
       //cal sum of arr
       int sum=0; 
       for(int i=0; i<n; i++){
         sum+= nums[i];
       }
       //handle  invalid cond -- %2 cond handle fraction and negative target
       if(sum < Math.abs(target) || (sum +target) %2 !=0){
        return 0;
       }
       int targetSum= (sum + target) /2;

    return cntSubsetSum(nums ,targetSum);
    }

    private static int cntSubsetSum(int[] nums ,int target){
        int n = nums.length;
        int[][] dp = new int[n+1][target+1];

        // sum=0 -->always true
        for(int i=0; i<=n; i++){
            dp[i][0]=1;
        }

        for(int i=1; i<= n; i++){
            for(int j=0; j<=target; j++){
                if(nums[i-1] <=j){
                    // include +exclude
                    dp[i][j] = dp[i-1][j-nums[i-1]] + dp[i-1][j]; 
                }
                else{
                    // exclude
                    dp[i][j] =dp[i-1][j];
                }
            }
        }
    return dp[n][target];
    }
    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 1, 1};
        int target = 3;
        int result = findTargetSumWays(nums, target);
        System.out.println(result);
    }

}
