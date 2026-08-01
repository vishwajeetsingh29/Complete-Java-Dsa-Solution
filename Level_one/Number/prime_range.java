package Level_one.Number;

import java.util.Scanner;

public class prime_range {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int end = input.nextInt();

        while (n <= end) {

            int count = 0;

            for (int i = 1; i <= n; i++) {
                if (n % i == 0) {
                    count++;
                }
            }

            if (count == 2) {
                System.out.println(n);
            }

            n++;
        }

        input.close();
    }
}