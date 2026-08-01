package Questions;

import java.util.*;

public class even {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = obj.nextInt();

        System.out.println("Even numbers till " + n + ":");

        for (int i = 0; i <= n; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

        obj.close();
    }
}