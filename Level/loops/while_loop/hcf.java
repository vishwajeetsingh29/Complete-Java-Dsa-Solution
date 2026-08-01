package Level.loops.while_loop;
import java.util.*;
public class hcf {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter second number");
        int a=input.nextInt();
        System.out.println("Enter second number");
        int b=input.nextInt();
    
        int i=1;
        int hcf=1;
        while(i<=a && i<=b){
            if(a%i==0 && b%i==0){
                hcf=i;
            }
         i++;
        }
        System.out.println("HCF=" + hcf);
    }
    
}

