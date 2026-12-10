package Hashing;

public class question7 {

    // This is the leetcode question number 383 in which we have to return true if the string ransomenote can be constructed using the string magazine.

    public static boolean can_construct(String ransomenote, String magazine){
        int[] freq = new int[26];
        for (int i = 0; i < magazine.length(); i++) {
            freq[magazine.charAt(i) - 'a']++;
        }
        for (int i = 0; i < ransomenote.length(); i++) {
            char ch = ransomenote.charAt(i);
            if (freq[ch - 'a'] == 0) {
                return false;
            }
            else{
                freq[ch - 'a']--;
            }
        }
        return true;
    }


    public static void main(String[] args) {
        String ransomenote = "a";
        String magazine = "b";
        System.out.println(can_construct(ransomenote,magazine));

    }
}
