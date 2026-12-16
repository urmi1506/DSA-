package BinarySearch;

public class PeakEle{
    public static int findPeakElement(int[] nums) {
        int n=nums.length;
        // Base Cases
        // 1.their is only 1 ele or 1st ele is peak
        if(n==1 || nums[0] > nums[1]) return 0;
        
        // 2.last ele is peak element
        if(nums[n-1] > nums[n-2]) return n-1;

        int low = 1;
        int high =n-2;
        // ele could +nt on any end so include both
        while(low <= high){
            int mid = low + (high-low) /2;
            // check mid ele could be ans
            if(nums[mid] > nums[mid-1] && nums[mid] > nums[mid+1]) return mid;
            // check right part
            else if(nums[mid] > nums[mid-1]) low = mid+1;
            // check left part
            else high =mid-1;
        }
    return -1;
    }
    public static void main(String[] args) {
        int nums[]={1,1,1,1,1,5,5};
        System.out.println(findPeakElement(nums));
    }
}
