package assignmentTwo;

import java.util.Scanner;

public class printSeries {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int N1 = sc.nextInt(); // number of terms to print
        int N2 = sc.nextInt(); // number to avoid multiples of
        int count = 0 ;
        int n =1 ; 
        while(count < N1){
            int hello = 3*n + 2;
            if(hello % N2 != 0){
                System.out.println(hello);
                count++;
            }
            n++;
        }
    }
}
