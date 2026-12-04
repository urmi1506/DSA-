package Easy;

import java.util.HashSet;

public class ContainDuplicate {
    public static boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums){
           if(!set.add(num)) return true;
        }
    return false;
    }
    public static void main(String[] args) {
        int[] nums = {1,2,3,1};

        boolean result = containsDuplicate(nums);
        System.out.println(result);
    }
}
