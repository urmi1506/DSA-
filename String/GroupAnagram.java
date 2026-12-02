package String;

import java.util.*;

public class GroupAnagram {
    public static List<List<String>> groupAnagrams(String[] strs) {
        // HashMap
        HashMap<String,List<String>> map = new HashMap<>();
        // Traverse str
        for(String s :strs){
            // convert str to charArr
            char[] charArr = s.toCharArray();
            // sort
            Arrays.sort(charArr);
            // convert charArr to str
            String sSorted = new String(charArr);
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
