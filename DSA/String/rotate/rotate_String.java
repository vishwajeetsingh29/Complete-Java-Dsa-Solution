package DSA.String.rotate;

import java.util.*;

public class rotate_String {

    public static boolean rotate_string(String s, String goal) {

        if (s.length() != goal.length()) {
            return false;
        }
        int n = s.length();
        StringBuilder str = new StringBuilder(s);
        while (true) {

            if (str.toString().equals(goal)) {
                return true;
            }

            char ch = str.charAt(0);
            str.deleteCharAt(0);
            str.append(ch);
            n--;

            if (n == 0) {
                break;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String goal = sc.nextLine();

        System.out.println(rotate_string(s, goal));

        sc.close();
    }
}