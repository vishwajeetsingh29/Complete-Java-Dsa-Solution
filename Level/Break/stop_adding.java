package Level.Break;
import java.util.*;
public class stop_adding {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        for(int i=0;i<n;i++){
            sum=sum+i;
            if(sum>=100){
              break;
            }
            System.out.println(sum);
        }
    }
    
}
