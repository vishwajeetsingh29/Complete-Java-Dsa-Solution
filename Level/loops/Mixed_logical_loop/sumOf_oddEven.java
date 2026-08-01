package Level.loops.Mixed_logical_loop;
import java.util.*;
public class sumOf_oddEven {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int evensum=0;
        int oddsum=0;
        for(int i=1;i<=n;i++){
            if(i%2==0){
                evensum=evensum+i;
            }
            else{
                oddsum=oddsum+i;
            }
        }
           System.out.println("sum of even"+evensum);
           System.out.println("sum of odd num="+oddsum);
    }
    
}
