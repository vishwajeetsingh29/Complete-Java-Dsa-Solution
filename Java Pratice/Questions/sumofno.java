package Questions;
import java.util.*;
public class sumofno {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n= input.nextInt();
        int sum=0;
        for(int i=0;i<=n;i++){
            sum=sum+i;

        }
        System.out.println("sum of numbers"+sum);
        input.close();
    }
    
}
