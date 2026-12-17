package Hashing;

import HackerRank.rotate_array;

public class question19 {

    // This is the leetcode question number 1160 in which we have to return the sum
    // of the length of the words that can be formed using the letters from the
    // string ch.

    public static int count_characters(String[] str, String ch){
        int[] hash = new int[26];
        for (int i = 0; i < ch.length(); i++) {
            hash[ch.charAt(i) - 'a']++;
        }
        int sum = 0;
        for (String words : str) {
            int[] count = new int[26];
            boolean good = true;
            for (int i = 0; i < words.length(); i++) {
                count[words.charAt(i) - 'a']++;
            }
            for (int i = 0; i < 26; i++) {
                if (count[i] > hash[i]) {
                    good = false;
                    break;
                }
            }
            if (good == true) {
                sum += words.length();
            }
        }
        return sum;
        
    }

    public static void main(String[] args) {
        String[] str = { "cat", "bt", "hat", "tree" };
        String ch = "atach";
        System.out.println(count_characters(str, ch));
    }
}
