package BinarySearch;

public class SingleEle {
    public static int singleNonDuplicate(int[] nums) {

        int n = nums.length;
        int low = 0;
        int high = n - 1;

        // Binary search until only one index remains
        while (low < high) {

            // Find the middle index
            int mid = low + (high - low) / 2;

            // Make mid even so we can compare
            // the expected pair: nums[mid] and nums[mid+1]
            if (mid % 2 == 1) {
                mid--;
            }

            // If both elements are equal, the pair is intact.
            // Therefore, the single element must be on the right.
            if (nums[mid] == nums[mid + 1]) {
                low = mid + 2;
            }

            // If elements are not equal, the pair is broken.
            // Therefore, the single element is at mid or on the left.
            else {
                high = mid;
            }
        }

        // When low == high, we have found the single element.
        return nums[low];
    }
    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 3, 3, 4, 4, 8, 8};
        int result = singleNonDuplicate(nums);
        System.out.println(result); 
    }
}
