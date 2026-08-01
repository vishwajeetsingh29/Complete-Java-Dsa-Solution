package Level.loops.while_loop;
import java.util.*;
public class palidrome {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int num=input.nextInt();
        int original =num;
        int rev=0;
        while(num>0){
            int lastdigit=num%10;
            rev=rev*10+lastdigit;
            num=num/10;
        }
        if(original==rev){
            System.out.println("palidrome");
        }
        else{
            System.out.println("Not palindrome");
        }
    }
    
}
