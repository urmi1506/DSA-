package String;

import java.util.HashMap;
import java.util.Map;

public class MaxFreqWord {
    public static String maximumFrequency(String s) {
        // 1. Break into words
        String[] words = s.trim().split(" ");

        // 2. Count
        Map<String, Integer> map = new HashMap<>();
        for (String w : words) {
            map.put(w, map.getOrDefault(w, 0) + 1);
        }

        // 3. Pick
        String best = "";
        int max = 0;
        for (String w : words) {  
            if (map.get(w) > max) {
                max = map.get(w);
                best = w;
            }
        }
        return best + " " + max;
    }
    public static void main(String[] args) {
        String s = "the quick brown fox jumps over the lazy dog the quick brown fox";
        String result = maximumFrequency(s);
        System.out.println(result);
    }
}
