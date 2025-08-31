package assignmentTwo;

import java.util.Scanner;

public class fibo {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int a = 0;
        int b = 1;
        for(int i=0;i<n;i++){
            int next = a+b;
            a=b;
            b=next;
        }
        System.out.println(a);
    }
}
