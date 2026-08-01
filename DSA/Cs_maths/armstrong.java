package DSA.Cs_maths;
import java.util.Scanner;
public class armstrong {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int original=n;
        int count=0;
        int sum=0;
        while (n>0) {
            count=count+1;
            n=n/10;
        }
        n=original;
        while (n>0) {
         int digit=n%10;
         sum=sum+(int) Math.pow(digit,count);
         n=n /10;         
        }
          if(sum==original){
        System.out.println("Armstrong Number");
         }
        else{
            System.out.println("Not an Armstrong Number");
        }

    }
    
}
