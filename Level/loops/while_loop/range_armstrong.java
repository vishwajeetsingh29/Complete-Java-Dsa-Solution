package Level.loops.while_loop;
import java.util.*;
public class range_armstrong {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int start=input.nextInt();
        int end=input.nextInt();
        for(int i=start;i<=end;i++){
            int original=i;
            int n=i;
            int count=0;
            

            while(n>0){
                count++;
                n=n/10;
            }
            n=original;
            int sum=0;
            while(n>0){
                int digit=n%10;
                int power=1;
                for(int x=0;x<count;x++){
                    power=power*digit;
                }
                sum+=power;
                n=n/10;
            }
            if(sum==original){
                System.out.println(original+" ");
            }
            else{
                System.out.println("Not Armstrong Number");
            }
        }
    }
    
}
