package Level.Mathematical_series.Ap_series;
import java.util.*;
public class first_nTerms_of_ap {
public static void main(String[] args) {
 Scanner sc=new Scanner(System.in);
 int a=sc.nextInt();
 int d=sc.nextInt();
 int n=sc.nextInt();
 for(int i=0;i<n;i++){
    System.out.println(a+i*d+" ");
 }
}    
}
