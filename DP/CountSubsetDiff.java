package DP;

public class CountSubsetDiff {
    public static int countPartitions(int[] arr, int diff) {
        int n=arr.length;
        int sum=0;
        for(int i=0; i<n; i++){
            sum += arr[i];
        }
        // invalid cond -- %2 cond handle fraction
        if (sum < diff || (sum + diff) % 2 != 0) {
            return 0;
        }
        
        int target = (diff + sum) /2;
        
    return cntSubsetSum(arr ,target);
    }
    private static int cntSubsetSum(int[]arr ,int target){
        int n=arr.length;
        int dp[][] =new int[n+1][target+1];
        // sum = 0 --always true
        for(int i=0; i<=n; i++){
            dp[i][0] =1;
        }
        
        for(int i=1; i<= n; i++){
            for(int j=0; j<=target; j++){
                if(arr[i-1] <= j){
                    dp[i][j] = dp[i-1][j-arr[i-1]] + dp[i-1][j];
                }
                else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
    return dp[n][target];
    }
    public static void main(String[] args) {
        int arr[] = {1, 1, 2, 3};
        int diff = 1;
        int result = countPartitions(arr, diff);
        System.out.println(result);
    }
}
