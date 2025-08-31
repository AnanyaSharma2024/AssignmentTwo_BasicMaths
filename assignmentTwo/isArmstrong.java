package assignmentTwo;

import java.util.Scanner;

public class isArmstrong {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int num = n;//COPY SO THAT THE ORIGINAL DOES NOT GET AFFECTED 
        int digit = 0;
        int sum = 0;
        //COUNT NO OF DIGITS
        int temp = num;
        while(temp>0){
            digit++;
            temp = temp / 10;
        }
        //SUM OF DIGITS RAISED TO THE POWER OF ITS COUNT OF DIGITS 
        temp = num;
        while(temp > 0){
            int rem = temp % 10;
            sum +=Math.pow(rem,digit);
            temp = temp / 10;
        }
        //CHECK IF ARMSTRONG
        if(sum == num){
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }
    }
}
