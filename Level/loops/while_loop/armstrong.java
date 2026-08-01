package Level.loops.while_loop;
import java.util.*;
public class armstrong {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int num=input.nextInt();
        int original=num;
        int count=0;
        while(num>0){
            count++;
            num=num/10;
        }
       num= original;
        int sum=0;
        while(num>0){
            int digit=num%10;
            int power=1;
            for(int i=0;i<count;i++){
                power=power*digit;
            }
            sum +=power;
            num=num/10;
        }
        if(sum==original){
            System.out.println("Armstrong Number");
        }else{
            System.out.println("Not Arstrong Number");
        }
    }
    
}
