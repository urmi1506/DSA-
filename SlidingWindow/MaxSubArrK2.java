package SlidingWindow;

public class MaxSubArrK2 {
    public static int maxSubarraySum(int[] arr, int k) {
        int n =arr.length;
        int maxSum = Integer.MIN_VALUE;
        // start pt & end pt
        int i =0; int j =0;
        int sum =0;
        // Travese upto end
        while(j < n){
            // cal sum 
            sum += arr[j];
            
            // window size --end - start +1 -->as 0 idx so include +1
            if(j-i+1 < k){
                j++;
            }
            else if (j-i+1 == k){
                // update maxSum
                maxSum =Math.max(sum ,maxSum);
                // remove i and add move both idx
                sum -= arr[i];
                i++;
                j++;
            }
        }
    return maxSum;
    }
    public static void main(String[] args) {
        int arr[] = { 1, 4, 2, 10, 2, 3, 1, 0, 20 };
        int k = 4;
        System.out.println(maxSubarraySum(arr, k));
    }
}
