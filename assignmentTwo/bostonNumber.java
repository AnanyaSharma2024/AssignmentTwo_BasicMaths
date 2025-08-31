package assignmentTwo;

import java.util.Scanner;

public class bostonNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Input: Read the number to be checked
        long n = sc.nextLong();
        long original = n; // Store the original value for later use

        // Step 1: Calculate sum of digits of the original number
        int sumOfDigits = 0;
        long temp = n;
        while (temp > 0) {
            sumOfDigits += temp % 10; // Add last digit
            temp /= 10;               // Remove last digit
        }

        // Step 2: Prime factorization and sum of digits of prime factors
        int sumOfPrimeDigits = 0;
        long i = 2;

        // Factor out all primes ≤ √n
        while (i * i <= n) {
            while (n % i == 0) {
                n /= i; // Divide out the prime factor

                // Add digits of the current prime factor `i`
                long pf = i;
                while (pf > 0) {
                    sumOfPrimeDigits += pf % 10;
                    pf /= 10;
                }
            }
            i++;
        }

        // Step 3: If `n` is still > 1, then it's a prime factor > √original
        if (n > 1) {
            while (n > 0) {
                sumOfPrimeDigits += n % 10;
                n /= 10;
            }
        }

        // Step 4: Compare both sums and print the result
        if (sumOfDigits == sumOfPrimeDigits) {
            System.out.println(1); // It's a Boston number
        } else {
            System.out.println(0); // Not a Boston number
        }
    }
}
