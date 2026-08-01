package Level.loops.while_loop;
import java.util.*;
public class factorial {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);

        int num=input.nextInt();
        int fact=1;

        while(num>0){
            fact=fact*num;
            num--;

        }
        System.out.println("Factorial ="+fact);
    }
    
}
