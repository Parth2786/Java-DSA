package Hashing;

public class question8 {

    // This is the leetcode question number 242 in which we have to return true if the string t is the anagram of the string s.

    public static boolean is_anagram(String s, String t){
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        for (int i : count) {
            if (i != 0) {
                return false;
            }
        }
        return true;
    }


    public static void main(String[] args) {
        String s = "anagram";
        String t = "nagaram";
        System.out.println(is_anagram(s, t));
    }
}
