package assignmentTwo;
import java.util.Scanner;
public class inverseOfNumber {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int pos = 1;
        int sum = 0;
        while(n > 0){
            int rem = n %10;
            sum += pos * Math.pow(10 , rem-1);
            n = n /10;
            pos++;
        }
        System.out.println(sum); 
    }
}