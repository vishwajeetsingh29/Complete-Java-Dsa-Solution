package Level.loops.for_loop;
import java.util.*;
public class factorial_ofNos {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int fact=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;
              System.out.println(fact);
        }
       
    }
    
}
