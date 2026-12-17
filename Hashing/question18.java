package Hashing;

public class question18 {

    // This is the leetcode question number 409 in which we have to return the longest pallindrome that can be made by using those letters.

    public static int longest_pallindrome(String str){
        int[] hash = new int[128];
        for (int i = 0; i < str.length(); i++) {
            hash[str.charAt(i)]++;
        }
        int length = 0;
        boolean odd = false;
        for (int i = 0; i < hash.length; i++) {
            if (hash[i] % 2 == 0) {
                length += hash[i];
            }
            else{
                length += hash[i] - 1;
                odd = true;
            }
        }
        if (odd == true) {
            length++;
        }
        return length;
    }

    public static void main(String[] args) {
        String str = "abccccdd";
        System.out.println(longest_pallindrome(str));
    }
}
