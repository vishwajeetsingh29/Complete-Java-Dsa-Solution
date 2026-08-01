package Level.Mathematical_series;
import java.util.*;
public class sumof_odd_no {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int sum=0;
        for(int i=0;i<=n;i++){
            if(i%2 !=0){
                sum=sum+i;
                System.out.println("odd no:"+"="+ sum);
            }
            else{
                System.out.println("Not odd number");
            }
        }
    }
}
