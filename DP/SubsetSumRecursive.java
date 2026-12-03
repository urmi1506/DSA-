package DP;

public class SubsetSumRecursive {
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
        int arr[] = {3, 34, 12, 5, 2};
        int sum = 9;
        boolean result = isSubsetSum(arr, sum);
        System.out.println(result);
    }
}
