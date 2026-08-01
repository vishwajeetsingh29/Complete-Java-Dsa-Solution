package Level_one.Number;
import java.util.*;


public class rang_armstrng {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int start=sc.nextInt();
        int end=sc.nextInt();
        for(int num=start;num<=end;num++){
            int original=num;
            int n=num;
            int count=0;
 //count digit
            while(n>0){
                count++;
                n=n/10;

            }
             n=original;
            int sum=0;

            //power calculation
            while(n>0){
            int digit=n%10;

            int power=1;
            for(int i=0;i<count;i++){
                power =power*digit;
            }
            sum+=power;
            n=n/10;
        }
        if(original==sum){
            System.out.println(original+":"+"Armstrong");
     }
     
    }
     
        
    }
    
}
