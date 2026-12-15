package SlidingWindow;

public class LongestSubString {
    public static int lengthOfLongestSubstring(String s) {
        int left =0;
        int freq[] = new int[128];
        int longest =0;

        for(int right=0; right<s.length(); right++){
            // check curr ele and add to freq
            char c = s.charAt(right);
            freq[c]++;

            // invalid cond -->duplicate
            while(freq[c] > 1){
                // remove ele
                freq[s.charAt(left)]--;
                left++;
            }
            // update len
            longest = Math.max(longest , right-left+1);
        }
    return longest;
    }
    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.println(lengthOfLongestSubstring(s));
    }
}
