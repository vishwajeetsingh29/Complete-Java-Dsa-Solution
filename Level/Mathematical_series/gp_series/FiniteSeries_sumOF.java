package Level.Mathematical_series.gp_series;
import java.util.*;
public class FiniteSeries_sumOF {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int n=sc.nextInt();
        if(x==1){
            System.out.println(n+1);
        }else{
            long sum=((long)Math.pow(x,n+1)-1)/(x-1);
            System.out.println(sum);
        }
    }
}
