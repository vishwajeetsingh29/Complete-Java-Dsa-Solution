package Level.Mathematical_series.Ap_series;
import java.util.*;
public class ap_series {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt(); //first term
        int d=sc.nextInt();//common difference
        int n=sc.nextInt();//term number

        int nthTerm=a+(n-1)*d;
        System.out.println("nth term="+nthTerm);
    }
    
}
