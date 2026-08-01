package DSA.Cs_maths;
import java.util.*;
public class armstrongno {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int temp=n;
        int r, sum=0;
        while(n>0){
            r=n%10;
            n=n/10;
            sum=sum +r*r*r;
        }
        if(temp==sum){
            System.out.println("its an armstrong number");
        }
        else {
            System.out.println("not an armstrong number");
        }

    }
    
}
