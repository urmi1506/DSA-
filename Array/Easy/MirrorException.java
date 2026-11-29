package Easy;

import java.util.HashSet;

public class MirrorException {
    public static int findMirrorException(int[] nums) {
        int n=nums.length;
        // Base case
        if(n == 0) return -1; 

        HashSet<Integer> set = new HashSet<>();
        // Store all array elements
        for (int num : nums) {
            set.add(num);
        }
        // Check reverse of every number
        for (int num : nums) {
            int reverse = reverseNo(num);

            if (!set.contains(reverse)) {
                return num;
            }
        }
    return -1;
    }

    private static int reverseNo(int n) {
        int rev = 0;

        while (n > 0) {
            int rem = n % 10;
            rev = rev * 10 + rem;
            n = n / 10;
        }
    return rev;
    }
    public static void main(String[] args) {
        int[] nums = {12, 21, 34, 43, 56};
        int result = findMirrorException(nums);
        System.out.println(result); 
    }
}
