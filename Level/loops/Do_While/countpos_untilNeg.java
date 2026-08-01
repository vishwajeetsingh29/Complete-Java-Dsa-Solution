package Level.loops.Do_While;
import java.util.*;
public class countpos_untilNeg {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int n;
    int count = 0;

    do {
        n = sc.nextInt();

        if (n > 0) {
            System.out.println("Positive Number: " + n);
            count++;
        } else {
            System.out.println("Negative Number:33"+n);
            break;
        }

    } while (n > 0);

    System.out.println("Count = " + count);
}
}