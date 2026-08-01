package Level_one.Number;
import java.util.*;

public class palindrome {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int original=n;
        int rev=0;
        while(n>0){
            int lastdigit=n%10;
            rev=rev*10+lastdigit;
            n=n/10;
        }
        if(original==rev){
            System.out.println("Palindrome");

        }
        else{
            System.out.println("Not palindrome");
        }
      
    }
    
}
