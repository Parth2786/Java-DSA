package Hashing;

public class question14 {

    // This is the leetcode question number 1941 in which we have to return true if the each character from the given string appears same as all other elements. 

    public static boolean are_equal(String str){
        int[] hash = new int[26];
        for (int i = 0; i < str.length(); i++) {
            hash[str.charAt(i) - 'a']++;
        }
        int freq = hash[str.charAt(0) - 'a'];
        for (int i = 0; i < hash.length; i++) {
            if (hash[i] != 0 && hash[i] != freq) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String str = "abacbc";
        System.out.println(are_equal(str));
    }
}
