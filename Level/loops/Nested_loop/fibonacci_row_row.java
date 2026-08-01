package Level.loops.Nested_loop;
import java.util.*;
public class fibonacci_row_row {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a=0 ,b=1;
        for(int i=1; i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(a+" ");
                int c=a+b;
                a=b;
                b=c;
            }
            System.out.println( );
        }
    }
    
}
