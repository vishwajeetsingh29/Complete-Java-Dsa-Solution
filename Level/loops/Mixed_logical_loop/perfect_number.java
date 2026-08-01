package Level.loops.Mixed_logical_loop;
import java.util.*;
public class perfect_number {
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
       int sum=0;
    for(int i=1;i<=n;i++){
     
        if(n%i==0){
            sum+=i;
        }
    }
    if(sum==n){
        System.out.println(n);

    }

   }    
}
