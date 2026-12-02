package String;

import java.util.*;


public class GroupAnagrams {
    public static List<List<String>> groupAnagrams(String[] strs) {
         // HashMap
        HashMap<String,List<String>> map = new HashMap<>();
    
        // Traverse currstr --convert str to chararr
        for(String s :strs){
            // create freq arr
            int[] freq = new int[26];
            // traverse char of currstr
            for(char c:s.toCharArray()){
                // increase cnt
                freq[c-'a']++;
            }
            // convert charArr to str
            String sSorted = Arrays.toString(freq);
            // check key exist or not
            map.putIfAbsent(sSorted,new ArrayList<>());
            // add original str to its grp
            map.get(sSorted).add(s);
        }
    // return all val from hashMap
    return new ArrayList<>(map.values());
    }
    public static void main(String[] args) {
        String[] strs = {"eat","tea","tan","ate","nat","bat"};
        
        List<List<String>> res = groupAnagrams(strs);
        System.out.println(res);
    }
}
