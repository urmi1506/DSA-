package SlidingWindow;

public class LongestSubString {
    public static int lengthOfmaxLenSubstring(String s) {
        int left =0;
        int freq[] = new int[128];
        int maxLen =0;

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
            // update len ,compare with window size -->right-left+1
            maxLen = Math.max(maxLen , right-left+1);
        }
    return maxLen;
    }
    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.println(lengthOfmaxLenSubstring(s));
    }
}
