package assignmentTwo;

import java.util.Scanner;

public class replaceThemAll {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        long n = in.nextLong();
        long result = 0 ;
        long mult = 1;
        //EDGE CASE
        if (n == 0) {
            System.out.println(5); // Replace 0 with 5
            return;
        }
        while(n>0){
            long rem = n % 10;
            if(rem == 0){
                rem = 5;
            }
            result += rem * mult; // STORING THE NUMBER 
            mult *= 10; // MULTIPLY JISSE 100 10 1000 WALI SPACE BANTI H 
            n = n / 10;
        }
        System.out.println(result);
    }
}
