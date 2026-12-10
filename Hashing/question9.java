package Hashing;

public class question9 {

    // This is thee leetcode question number 387 in which we have to return the index of the first character from the string that occurs only once in the whole string.

    public static int first_unique(String s){
        int[] hash = new int[26];
        for (int i = 0; i < s.length(); i++) {
            hash[s.charAt(i) - 'a']++;
        }
        for (int i = 0; i < s.length(); i++) {
            if (hash[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }
        return -1;
    }


    public static void main(String[] args) {
        String s = "leetcode";
        System.out.println(first_unique(s));
    }
}
