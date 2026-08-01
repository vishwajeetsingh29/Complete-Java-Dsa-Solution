package Level.loops.while_loop;
import java.util.*;
public class sum_of_digit {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int sum=0;
        while(n>0){
            int lastdigit= n%10;
            sum=sum+lastdigit;
            n=n/10;
        }
        System.out.println("sum of digits:"+ sum);
        input.close();
    }
}
