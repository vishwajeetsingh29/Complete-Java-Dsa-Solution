package Level.Mathematical_series.gp_series;
import java.util.*;
public class taylor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter x:");
        double x=sc.nextDouble();

        System.out.println("Enter number of terms:");
        int n=sc.nextInt();

        double sum=0;
        double term=x;
        for(int i=1;i<=n;i++){
            sum+=term;
            term=term*(-x)/(i+1);
        }
        System.out.println("Sum=" +sum);
    }
    
}
