package assignmentTwo;

import java.util.Scanner;

public class lcm {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        int N1 = in.nextInt();
        int N2 = in.nextInt(); 

        int dividend = N1;
        int divisor = N2;
        //FINDING HCF
        while(dividend % divisor != 0){
            int rem = dividend % divisor;
            dividend = divisor;
            divisor = rem;
        }
        //GCD FOUND
        int hcf = divisor;
        //FORMULA TO CALCULATE LCM
        int lcm = (N1 * N2) / hcf;

        System.out.println(lcm);
    }
}
