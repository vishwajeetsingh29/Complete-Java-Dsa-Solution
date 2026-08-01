package Level.Mathematical_series.gp_series;
import java.util.*;
public class upto_2n {
    public static long sumOfseries(int n){
        return (long)Math.pow(2, n+1)-1;
    }
    public static void main(String[] args) {
        int n=5;
        System.out.println(sumOfseries(n));
        
    }
    
}
