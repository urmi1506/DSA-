package Medium;
    
import java.util.HashMap;
import java.util.Map;

public class LongestSubarrSum {

    static int longestSubarray(int[] arr, int k) {

        // Stores:
        // Key   = Prefix Sum
        // Value = First index where that prefix sum occurred
        Map<Integer, Integer> mp = new HashMap<>();

        // Stores the cumulative sum while traversing the array
        int prefSum = 0;

        // Stores the maximum length of a subarray having sum k
        int res = 0;

        // Traverse the array only once
        for (int i = 0; i < arr.length; i++) {

            // Step 1: Update the running prefix sum
            prefSum += arr[i];

            // Step 2: Check if the entire subarray
            // from index 0 to i has sum equal to k
            if (prefSum == k) {

                // Length of subarray from index 0 to i
                res = i + 1;
            }

            // Step 3: Check whether a previous prefix sum
            // equal to (current prefix sum - k) exists
            else if (mp.containsKey(prefSum - k)) {

                // Find the index where the required
                // previous prefix sum first occurred
                int prevIndex = mp.get(prefSum - k);

                // Calculate the length of the subarray
                // between prevIndex + 1 and current index
                int subLen = i - prevIndex;

                // Update maximum subarray length
                res = Math.max(res, subLen);
            }

            // Step 4: Store the prefix sum and its index
            // only if it has not appeared before.
            // We keep the first occurrence because an
            // earlier index produces a longer subarray.
            if (!mp.containsKey(prefSum)) {

                mp.put(prefSum, i);
            }
        }

        // Return the longest subarray length
        return res;
    }

    public static void main(String[] args) {

        int[] arr = {10, 5, 2, 7, 1, -10};
        int k = 15;

        System.out.println(longestSubarray(arr, k));
    }
}


