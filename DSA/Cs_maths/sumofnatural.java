package DSA.Cs_maths;
import java.util.*;
public class sumofnatural {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int sum=0;
        for(int i=0;i<=n;i++){
            sum=sum+i;
            System.out.print( " Sum = " + sum +" + " + i );
            System.out.println(" = " + sum);
        }
        System.out.println( "Final Ans:" + sum);

    }
    
}
