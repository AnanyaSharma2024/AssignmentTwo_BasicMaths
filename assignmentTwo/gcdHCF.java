package assignmentTwo;
import java.util.Scanner;
public class gcdHCF {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int dividend = in.nextInt();
        int divisor = in.nextInt(); 
        while(dividend % divisor != 0){
            int rem = dividend % divisor;
            dividend = divisor;
            divisor = rem;
        }
        System.out.println(divisor);
    }
}
