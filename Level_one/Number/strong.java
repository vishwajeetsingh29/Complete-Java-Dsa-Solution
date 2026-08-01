package Level_one.Number;
import java.util.*;
public class strong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int org=n;
        int sum=0;
        int fact=1;
     
         while(n>0){
             int digit=n%10;
             for(int i=1;i<=n;i++){
                fact=fact*i;
         }
         sum=sum+fact;
         n=n/10;
        }
        if(sum==org){
            System.out.println(org+"Strong Number.");
        }else{
            System.out.println(org+"Not Strong Number");
        }
    }
    
}

