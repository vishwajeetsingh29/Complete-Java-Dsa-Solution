package Level.Mathematical_series.sumOf_natural;
import java.util.*;
public class naturalNo_sumOf_Sq {
 
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        long sum=(long)n*(n+1)*(2*n+1)/6;
        System.out.println(sum);    

    }
}
