package Level.Mathematical_series;
import java.util.*;
public class sumoffirst_naturalno {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int sum=0;
        for(int i=0;i<=n;i++){
            sum=sum+i;

        }
        System.out.println(sum);
    }
    
}
