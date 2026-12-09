package DP;

import java.util.ArrayList;

public class SubsetMinDiff {
    public static int minDifference(int arr[]) {
        int n=arr.length;
        // 1.cal Range
        int range =0;
        for(int num : arr){
            range += num;
        } 
        
        // 2.subset sum
        boolean dp[][] = new boolean[n+1][range+1];
        
        // sum = 0 always possible
        for(int i = 0; i <= n; i++){
            dp[i][0] = true;
        }
        
        for(int i=1; i<=n; i++){
            for(int j=1; j<= range; j++){
                if(arr[i-1] <= j){
                    dp[i][j] = dp[i-1][j-arr[i-1]] ||
                               dp[i-1][j];
                }
                else{
                    dp[i][j] =dp[i-1][j];
                }
            }
        }
        // 3.store all possible subset
        ArrayList<Integer> list = new ArrayList<>();
        // upto range /2 --as s2 will find automattically by using range-2s1
        for(int i=0; i<=range/2;i++){
            if(dp[n][i]) list.add(i);
        }
        
        // 4.find min diff
        int mn =Integer.MAX_VALUE;
        for(int i=0; i<list.size(); i++){
            mn =Math.min(mn,range-2*list.get(i));
        }
    return mn;
    }
    public static void main(String[] args) {
        int arr[] = {1, 6, 11, 5};
        int result = minDifference(arr);
        System.out.println(result);
    }
}
