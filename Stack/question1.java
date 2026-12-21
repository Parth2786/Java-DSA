package Stack;
import java.util.*;


public class question1 {

    // This is the leetcode question number 1441 in which we have to build an array with the stack operation.

    public static List<String> build_array(int[] target, int n){
        List<String> ans = new ArrayList<>();
        int j = 0;
        for (int i = 1; i <= n; i++) {
            ans.add("Push");
            if (i == target[j]) {
                j++;
            }
            else{
                ans.add("Pop");
            }
            if (j == target.length) {
                break;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] target = {1,3};
        int n = 3;
        List<String> answer = build_array(target, n);
        for (String str : answer) {
            System.out.print(str + " ");
        }
        
    }
}
