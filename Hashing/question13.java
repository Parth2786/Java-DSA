package Hashing;

public class question13 {

    // This is the leetcode question number 645 in which we have given the array nums of size n and one number in that array is repeted twice and one is missing so we have to return the number that appeared twice and the number that is missing from the array.

    public static int[] find_error(int[] nums){
        int[] hash = new int[1001];
        for (int i = 0; i < nums.length; i++) {
            hash[nums[i]]++;
        }
        int[] ans = new int[2];
        for (int i = 0; i < nums.length; i++) {
            if (hash[i] == 2){
                ans[0] = i;
            }
            if (hash[i] == 0){
                ans[1] = i;
            }
        }
        return ans;
    }


    public static void main(String[] args) {
        int[] nums = {1,2,2,4};
        int[] ans = find_error(nums);
        for (int i : ans) {
            System.out.print(i + " ");
        }
    }
}
