package Level.loops.Do_While;
import java.util.*;
public class takeinputs_untilzero_isentered {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n;
        int sum=0;
        do{
            n=input.nextInt();
            sum=sum+n;


        }while(n!=0);
        System.out.println("sum="+sum);
    }
}
