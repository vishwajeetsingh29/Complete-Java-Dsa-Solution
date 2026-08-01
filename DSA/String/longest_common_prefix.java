package DSA.String;
import java.util.*;

public class longest_common_prefix {

    public static String longestCommonPrefix(String[] mystr) {

        if (mystr == null || mystr.length == 0) {
            return "";
        }

        // Sort the array
        Arrays.sort(mystr);

        // First and last strings after sorting
        char[] first = mystr[0].toCharArray();
        char[] last = mystr[mystr.length - 1].toCharArray();

        StringBuilder res = new StringBuilder();

        // Compare up to the smaller length
        int len = Math.min(first.length, last.length);

        for (int i = 0; i < len; i++) {
            if (first[i] == last[i]) {
                res.append(first[i]);
            } else {
                break;
            }
        }

        return res.toString();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of strings: ");
        int n = sc.nextInt();
        sc.nextLine(); // Consume newline

        String[] mystr = new String[n];

        System.out.println("Enter the strings:");

        for (int i = 0; i < n; i++) {
            mystr[i] = sc.nextLine();
        }

        String result = longestCommonPrefix(mystr);

        System.out.println("Longest Common Prefix: " + result);

        sc.close();
    }
}