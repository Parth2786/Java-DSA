package Hashing;

import java.util.Scanner;

public class Character_hashing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        int[] hash = new int[26];
        char[] ch = s.toCharArray();
        for (int i = 0; i < s.length(); i++) {
            hash[ch[i] - 'a'] += 1;
        }

        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            char c = sc.next().charAt(0);
            System.out.println(hash[c - 'a']);
        }

    }
}
