package Arrays;

public class question55 {

    public static int second_highest(String str){
        int n = str.length();
        int highest = -1;
        int second_highest = -1;
        for (int i = 0; i < n; i++) {
            if (Character.isDigit(str.charAt(i))) {
                int digit = str.charAt(i) - '0';
                if (digit > highest) {
                    second_highest = highest;
                    highest = digit;
                }
                else if(digit > second_highest && highest != digit){
                    second_highest = digit;
                }
            }
        }
        return second_highest;

    }

    public static void main(String[] args) {
        String str = "dfa11111afd";
        System.out.println(second_highest(str));    
    }
}
