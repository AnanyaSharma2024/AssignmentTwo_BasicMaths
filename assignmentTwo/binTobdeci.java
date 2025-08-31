package assignmentTwo;

import java.util.Scanner;

public class binTobdeci {
    public static void main(String[] args){
        Scanner in = new Scanner (System.in);
        int n = in.nextInt();
        int sum = 0 ;
        int mult = 0;
        while(n > 0){
            int rem = n % 10;// GET THE RIGHTMOST DIGIT
            sum += rem * Math.pow(2,mult);// MULTIPLY BY POWER OF 2 
            n = n / 10; // REMOVE LAST DIGIT
            mult++;// INCREASE POWER
        }
        System.out.println(sum);
    }
}
