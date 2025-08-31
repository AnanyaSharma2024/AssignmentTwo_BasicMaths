package assignmentTwo;

import java.util.Scanner;

public class printArmstrong {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        int N1 = in.nextInt();
        int N2 = in.nextInt();

        for(int i = N1; i <= N2; i++){
            int original = i;//keep original to compare later
            int sum = 0 ;//sum of digits raised to power
            int digits = 0;//to count number of digits in the number

            int temp = i;
            while ( temp > 0){
                digits++;
                temp /= 10;//remove the last digit
            }
            temp = i;
            while(temp > 0){
                int digit = temp %10;//get the last digit
                sum +=Math.pow(digits,digit);//add digit^digits to sum
                temp /= 10;///remove the last digit
            }
            if(sum == original){
                System.out.println(original);
            }
        }
    }
}
