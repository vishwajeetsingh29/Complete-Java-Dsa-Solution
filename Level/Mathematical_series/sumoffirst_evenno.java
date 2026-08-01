package Level.Mathematical_series;
import java.util.*;
public class sumoffirst_evenno {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int sum=0;
        for(int i=0;i<=n;i++){
            if(i%2==0){
                sum+=i;
                System.out.println("Even: ="+sum);
            }
            else{
                System.out.println("Not Even");
            }

        }

    }
    
}
