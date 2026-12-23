package DP;

import java.util.Arrays;

public class ClimbStairsDPRec {
    public static int climbStairs(int n) {
       int[] dp = new int[n+1];
       Arrays.fill(dp ,-1);

    return rec(n,dp);
    }
    private static int rec(int n , int[] dp){
        if(n == 0 || n==1) return 1;
        
        if(dp[n] != -1){
            return dp[n];
        }
    return rec(n-1 ,dp) + rec(n-2 ,dp);
    }
    public static void main(String[] args) {
        System.out.println(climbStairs(5));
    }
}
