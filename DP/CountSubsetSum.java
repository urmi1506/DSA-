package DP;

public class CountSubsetSum {
     static int perfectSum(int[] arr, int target) {
        // code here
        int n=arr.length;
        
        int[][] dp = new int[n+1][target+1];
        
        // base case --sum=0 always possible
        for(int i=0; i<=n; i++){
            dp[i][0] = 1;
        }
        
        for(int i=1; i<=n; i++){
            for(int j=0; j<=target; j++){
                
                if(arr[i-1] <= j){
                    dp[i][j] = dp[i-1][j] + dp[i-1][j-arr[i-1]];
                }
                else{
                    dp[i][j] =dp[i-1][j];
                }
            }
        }
    return dp[n][target];
    }
    public static void main(String[] args) {
        int arr[] = {2, 3, 5, 6, 8, 10};
        int target = 10;
        int result = perfectSum(arr, target);
        System.out.println(result);
    }
}
