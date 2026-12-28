package PrefixSum;

public class RangeSum {
    static int[] prefix;
    public static void NumArray(int[] nums) {
        int n= nums.length;
        prefix = new int[n+1];
        
        for(int i=0; i<n; i++){
            prefix[i+1] = prefix[i] + nums[i];
        }
    }
    
    public static int sumRange(int left, int right) {
        return prefix[right+1] - prefix[left];
    }

    public static void main(String[] args) {
        int[] nums = {-2, 0, 3, -5, 2, -1};

        NumArray(nums);

        System.out.println(sumRange(0, 2));
        System.out.println(sumRange(2, 5)); 
        System.out.println(sumRange(0, 5)); 
    }
}
