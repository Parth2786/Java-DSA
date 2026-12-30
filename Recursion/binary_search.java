package Recursion;

// Binary search using the recursion.

public class binary_search {

    public static int binary_search(int[] arr, int target, int start, int end){
        if (start > end) {
            return -1;
        }
        int mid = start + (end - start) / 2;
        if (target == arr[mid]) {
            return mid;
        }
        if (target < arr[mid]) {
            return binary_search(arr, target, start, mid - 1);
        }
        return binary_search(arr, target, mid + 1, end);
    }

    public static void main(String[] args) {
        int[] arr = {1,4,6,23,56,89};
        System.out.println(binary_search(arr, 23, 0, arr.length - 1));
    }
}
