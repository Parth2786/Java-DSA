package Hashing;
import java.util.*;

public class question21 {

    // This is the leetcode question number 290 in which we have to return true if s follows the same pattern.

    public static boolean word_pattern(String pattern, String s){
        String[] words = s.split(" ");
        if (pattern.length() != words.length) {
            return false;
        }
        int[] hash = new int[26];
        HashMap<String, Integer> map = new HashMap<>();
        for (int i = 0; i < pattern.length(); i++) {
            char ch = pattern.charAt(i);
            String word = words[i];
            if (hash[ch - 'a'] != map.getOrDefault(word, 0)) {
                return false;
            }
            hash[ch - 'a'] = i + 1;
            map.put(word, i + 1);
        }
        return true;
    }

    public static void main(String[] args) {
        String pattern = "abba";
        String s = "dog cat cat dog";
        System.out.println(word_pattern(pattern, s));
    }
}
