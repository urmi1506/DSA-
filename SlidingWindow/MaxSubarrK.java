package SlidingWindow;

public class MaxSubarrK {
     public static int maxSubarraySum(int[] arr, int k) {
        int n =arr.length;
        int maxSum = Integer.MIN_VALUE;
        // n-k +1 --window size --> not took n bcz not maintain k elements in last window
        for(int i=0; i<n-k+1; i++){
            int currSum =0;
            for(int j=0; j<k; j++){
                // cal sum --arr[i+j] --cal sum of k elements else only arr[j] ->cal sum of first k elements repeatatively
                currSum += arr[i+j];
            }
            // update maxSum
            maxSum =Math.max(maxSum ,currSum);
        }
    return maxSum;
    }
    public static void main(String[] args) {
        int arr[] = { 1, 4, 2, 10, 2, 3, 1, 0, 20 };
        int k = 4;
        System.out.println(maxSubarraySum(arr, k));
    }
}
