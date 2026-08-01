



package Level_one.Number;
import java.util.*;
public class sum_of_natural_no {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int sum=0;
        //int b=input.nextInt();
        for(int i=0;i<=n;i++){
         sum+=i;
        }
        System.out.println(sum);

    }
    
}
