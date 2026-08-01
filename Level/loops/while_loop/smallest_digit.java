package Level.loops.while_loop;
import java.util.*;
public class smallest_digit {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int small=9;
        while(n!=0){
            int d=n%10;
            if(d<small){
                small=d;
            }
            n=n/10;
        }
        System.out.println(small);

    }
    
}
