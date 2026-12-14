package Hashing;

public class question11 {

    // This is the leetcode question number 349 in which we have to find the intersection elements of the two given arrays.

    public static int[] intersection_element(int[] nums1, int[] nums2){
        int[] hash1 = new int[101];
        int[] hash2 = new int[101];
        for (int i = 0; i < nums1.length; i++) {
            hash1[nums1[i]]++;
        }
        for (int i = 0; i < nums2.length; i++) {
            hash2[nums2[i]]++;
        }
        int count = 0;
        for (int i = 0; i < hash1.length; i++) {
            if (hash1[i] > 0 && hash2[i] > 0) {
                count++;
            }
        }
        int[] ans = new int[count];
        int index = 0;
        for (int i = 0; i < hash1.length; i++) {
            if (hash1[i] > 0 && hash2[i] > 0) {
                ans[index] = i;
                index++;
            }
        }
        return ans;
    }


    public static void main(String[] args) {
        int[] nums1 = {1,2,2,1};
        int[] nums2 = {2,2};
        int[] ans = intersection_element(nums1, nums2);
        for (int i : ans) {
            System.out.print(i + " ");
        }
    }
}
