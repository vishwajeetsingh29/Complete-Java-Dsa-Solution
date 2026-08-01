
package method.questions;
import java.util.*;
public class builtin {
    public static int sqr(int a){
        return a;
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print(" Enter A Number: ");
        int a=input.nextInt();
        double sol= Math.sqrt(a);
        System.out.println(("Sqaure of number is :"+sol));
        input.close();
    }
}
