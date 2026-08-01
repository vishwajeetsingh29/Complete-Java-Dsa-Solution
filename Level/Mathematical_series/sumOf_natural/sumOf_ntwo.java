package Level.Mathematical_series.sumOf_natural;
import java.util.*;
public class sumOf_ntwo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        long sum= (long) n*(n+1)/2;
        System.out.println(sum);
    }
    
}