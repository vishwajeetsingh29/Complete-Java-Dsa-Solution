package DSA.Cs_maths;
import java.util.*;
public class digitno {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int count=0;
        while(n!=0){
            int digit=n%10;
            n=n/10;
            count++;
        }
System.out.println(count);
    }
    
}
