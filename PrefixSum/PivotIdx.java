package PrefixSum;

public class PivotIdx {
    public static int pivotIndex(int[] nums) {
        int n= nums.length;
        // Traverse arr
        for(int i=0; i<n; i++){
            int leftSum = 0;
            int rightSum = 0;
            // cal leftSum
            for(int j=0; j<i; j++){
                leftSum += nums[j];
            }
            // cal rightSum
            for(int j=i+1; j<n; j++){
                rightSum += nums[j];
            }
            // check leftSum == rightSum
            if(leftSum == rightSum) return i;
        }
    return -1;
    }
    public static void main(String[] args) {
        int []nums={1,7,3,6,5,6};
        int res = pivotIndex(nums);
        System.out.println(res);
    }
}
