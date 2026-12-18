package Hashing;
import java.util.*;

public class question22 {

    // This is the leetcode question number 128 in which we have to return the length of the longest consecutive elements sequence.

    public static int longest_consecutive(int[] nums){
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i : nums) {
            map.put(i, 1);
        }
        int max_len = 0;
        for (int num : map.keySet()) {
            if (!map.containsKey(num - 1)) {
                int current_num = num;
                int length = 1;
                while(map.containsKey(current_num + 1)) {
                    current_num++;
                    length++;
                }
                max_len = Math.max(max_len, length);
            }
        }
        return max_len;
    }


    public static void main(String[] args) {
        int[] nums = {100,4,200,1,3,2};
        System.out.println(longest_consecutive(nums));
    }
}
