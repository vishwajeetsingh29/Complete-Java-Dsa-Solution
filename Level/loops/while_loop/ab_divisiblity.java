package Level.loops.while_loop;
import java.util.*;
public class ab_divisiblity {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a: ");
        int a=input.nextInt();
        System.out.print("Enter b: ");
        int b=input.nextInt();
        while(a<=b) {
            if(a%7==0){
                System.out.println(a+" ");
            }
            a++;
        }

    }
    
}
