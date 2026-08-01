package Level.loops.Do_While;
import java.util.*;

 
public class odd_even {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int i=0;
        int sum=0;
        do{
           if(i%2==0){
            System.out.println("Even"+i);

           }else{
            System.out.println("odd"+i);
           } 
           sum=sum+i;
            i++;
        }
      
        while(i<=n);
        System.out.println("sum="+sum);
        
    }
    
}
