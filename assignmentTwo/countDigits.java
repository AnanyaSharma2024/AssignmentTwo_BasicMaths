package assignmentTwo;

import java.util.Scanner;

public class countDigits {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        int target = in.nextInt();
        int count = 0;
        while(num > 0){
            int rem = num % 10;//TO GET THE LAST DIGIT
            if(rem == target){
                count++;
            }
            num = num / 10;//REMOVE LAST DIGIT
        }
        System.out.println(count);
    }
}
