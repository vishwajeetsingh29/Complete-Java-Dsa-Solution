package Level.loops.while_loop;
import java.util.*;

public class count_of_digit {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int num=input.nextInt();
        int count=0;
        while(num>0){
            
            num=num/10;
            count++;

        }
        System.out.println("count of last digit : "+ count);
    }
    
}
