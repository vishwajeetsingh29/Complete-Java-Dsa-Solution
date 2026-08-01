package Level.loops.while_loop;
import java.util.*;
public class big_digit {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int bigest=0;
        while(n!=0){
            int d=n%10;
            if(d>bigest){
                bigest=d;
            }
            n=n/10;
        }
        System.out.println(bigest);
    }

    
}
