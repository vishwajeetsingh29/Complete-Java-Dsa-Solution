

package Level_one.Number;
import java.util.*;

public class swapusing_mathlogic {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a=input.nextInt();
        int b=input.nextInt();
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("a" + a + " " + "b" + b);
    }
}
