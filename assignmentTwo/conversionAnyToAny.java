package assignmentTwo;

import java.util.Scanner;

public class conversionAnyToAny {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);

        int sb = in.nextInt();  // Source base
        int db = in.nextInt();  // Destination base
        int sn = in.nextInt();  // Number in source base

        // -------- Step 1: Convert source number to decimal --------
        int decimal = 0;
        int power = 0;
        int temp = sn;  // Use temp so sn isn't lost

        while (temp > 0) {
            int rem = temp % 10;                            // Get last digit
            decimal += rem * (int)Math.pow(sb, power);      // Multiply with base^power
            temp = temp / 10;                               // Remove digit
            power++;                                        // Increase position
        }

        // -------- Step 2: Convert decimal to destination base --------
        int result = 0;
        int place = 1;
        int num = decimal;

        while (num > 0) {
            int rem = num % db;           // Get remainder in destination base
            result = result + rem * place; // Build result number
            num = num / db;               // Reduce number
            place = place * 10;           // Increase place value
        }

        // -------- Output the final converted number --------
        System.out.println(result);
    }
}
