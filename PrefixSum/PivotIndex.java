package PrefixSum;

public class PivotIndex {
    public static int pivotIndex(int[] nums) {
        int n= nums.length;
        // cal totalSum
        int totalSum=0;
        for(int num : nums){
            totalSum += num;
        }
        // Traverse arr
        int leftSum = 0;
        for(int i=0; i<n; i++){
            // cal rightSum
            int rightSum = totalSum - leftSum -nums[i];
            
            // check leftSum == rightSum
            if(leftSum == rightSum) return i;

            // update leftSum
            leftSum += nums[i];
        }
    return -1;
    }
    public static void main(String[] args) {
        int []nums={1,7,3,6,5,6};
        int res = pivotIndex(nums);
        System.out.println(res);
    }
}
