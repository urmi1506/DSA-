package DP;

public class EqualPartitionRec {
     public static boolean canPartition(int[] arr) {
        int n=arr.length;
        // cal overall sum of arr
        int sum =0;
        for(int i=0; i<n; i++){
            sum += arr[i];
            
        }
        // odd -->partition not possible
            if(sum % 2 != 0){
                return false;
            }
    return isSubsetSum(arr ,sum/2);
    }
    static boolean isSubsetSum(int arr[], int sum) {
        // code here
        int n= arr.length;
    return subsetSumRec(arr ,n ,sum);
        
    }
    static boolean subsetSumRec(int[]arr ,int n ,int sum){
        // Base case
        if(sum == 0) return true;
        
        if(n == 0) return false;
        
        if(arr[n-1] <= sum){
            // include || exclude
            return subsetSumRec(arr ,n-1,sum-arr[n-1]) ||
                   subsetSumRec(arr,n-1,sum);
        }
    // else exclude
    return subsetSumRec(arr,n-1,sum);
    }
    public static void main(String[] args) {
        int arr[] = {1, 5, 11, 5};
        boolean result = canPartition(arr);
        System.out.println(result);
    }
}
