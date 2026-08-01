package Questions;
import java.util.*;
public class smofnatural{
    public static void main(String[] args) {
        System.out.println("Enter natural Number:");
        Scanner obj = new Scanner(System.in);
        int n=obj.nextInt();
        int sum=0;
        for(int i =1; i<=n ; i++){

           sum= sum+i;

        }
        System.out.println("Sum of natural Number is:"+ sum);
        obj.close();

    }
    
}