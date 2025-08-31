package assignmentTwo;

import java.util.Scanner;

public class chewbaccaNumber {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        long n = in.nextLong();      // Use long to handle up to 10^18
        long ans = 0;                // Final answer number
        long place = 1;              // Place value: 1, 10, 100...

        while(n > 0){
            int rem = (int)(n % 10);     // Get the last digit
            n = n / 10;                  // Remove the last digit

            int inverted = 9 - rem;      // Invert the digit

            // Choose the smaller of original and inverted digit
            int finalDig = (inverted < rem) ? inverted : rem;

            // Special case: Don't let the first digit become zero
            if(n == 0 && finalDig == 0){
                finalDig = rem;
            }

            // Add final digit to answer at correct place
            ans = ans + (finalDig * place);
            place = place * 10;
        }

        System.out.println(ans);
    }
}
