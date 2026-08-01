package Level.Mathematical_series.Ap_series;
import java.util.*;
public class sum_of_first_nTerms {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    int d=sc.nextInt();
    int n=sc.nextInt();
    int sum=n*(2*a+(n-1)*d)/2;
    System.out.println("Sum ="+sum);
}    
}
