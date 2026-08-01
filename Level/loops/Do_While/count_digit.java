package Level.loops.Do_While;
import java.util.*;
public class count_digit {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n =input.nextInt();
          int count=0;
        do{
            count++;
            n=n/10;      
        }
        while(n!=0);
          
        System.out.println("Number of digits="+count);
    }
    
}
