package Level.Mathematical_series.gp_series;
import java.util.*;
public class find_nthterms {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int r=sc.nextInt();
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            System.out.println((int)(a*Math.pow(r,i))+" ");
        }
    }
    
}
