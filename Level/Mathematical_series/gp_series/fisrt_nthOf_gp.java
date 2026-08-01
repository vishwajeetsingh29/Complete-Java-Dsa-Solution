package Level.Mathematical_series.gp_series;
import java.util.*;
public class fisrt_nthOf_gp {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int r=sc.nextInt();
        int n=sc.nextInt();
        int term=a;
        for(int i =1;i<=n;i++){
            System.out.println(term+ " ");
            term=term*r;

        }
    }
    
}
