package Level.loops.Mixed_logical_loop;
import java.util.*;
public class perfect_no {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=1;
        for(int i=2;i*i<=n;i++){
            if(n%i==0){
                sum+=i;
                if(i!=n/i){
                    sum+=n/i;
                }
            }
        } if(n==1){
            System.out.println("1 is not a perfect number");
        }
         else if(sum==n){
            System.out.println(n+" is a perfect Number");
        }else{
            System.out.println(n +"is Not a perfect Number");
        }

    }
}
