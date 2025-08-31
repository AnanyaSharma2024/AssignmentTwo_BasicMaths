package assignmentTwo;

import java.util.*;

public class simpleInput {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        int sum = 0;

        while (in.hasNextInt()) {
            int num = in.nextInt();
            sum += num;

            if (sum < 0) {
                break;
            }
            System.out.println(num);
        }
    }
}

