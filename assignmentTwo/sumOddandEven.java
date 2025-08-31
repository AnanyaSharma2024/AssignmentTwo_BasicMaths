package assignmentTwo;

import java.util.Scanner;

public class sumOddandEven {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int even = 0;
        int odd = 0;
        int pos = 1;

        while (n > 0) {
            int rem = n % 10;
            if (pos % 2 == 1) {
                odd += rem;  // sum of odd placed digits
            } else {
                even += rem; // sum of even placed digits
            }
            n = n / 10;
            pos++;
        }

        System.out.println(odd);
        System.out.println(even);
    }
}
