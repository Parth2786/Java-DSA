package Hashing;

public class question20 {

    // This is the leetcode question number 205 in which we have to return true if the characters in s can be replaced to get t.

    public static boolean is_isomorphic(String s, String t){
        int[] hash1 = new int[128];
        int[] hash2 = new int[128];
        for (int i = 0; i < s.length(); i++) {
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);
            if (hash1[ch1] != hash2[ch2]) {
                return false;
            }
            hash1[ch1] = i + 1;
            hash2[ch2] = i + 1;
        }
        return true;
    }

    public static void main(String[] args) {
        String s = "egg";
        String t = "add";
        System.out.println(is_isomorphic(s, t));
    }
}
