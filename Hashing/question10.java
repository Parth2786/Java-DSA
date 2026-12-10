package Hashing;

public class question10 {

    // This is the leetcode question number 389 in which we have to return the character that was added at random position in the string t by comparing it with the string s.

    public static char difference(String s , String t){
        int[] hash = new int[26];
        for (int i = 0; i < t.length(); i++) {
            hash[t.charAt(i) - 'a']++;   
        }
        for (int i = 0; i < s.length(); i++) {
            hash[s.charAt(i) - 'a']--;
        }
        for (int i = 0; i < hash.length; i++) {
            if (hash[i] == 1) {
                return (char) (i + 'a');
            }
        }
        return ' ';
    }


    public static void main(String[] args) {
        String s = "abcd";
        String t = "abcde";
        System.out.println(difference(s, t));
    }
}
