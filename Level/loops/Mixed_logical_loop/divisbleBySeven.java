package Level.loops.Mixed_logical_loop;
import java.util.*;
public class divisbleBySeven {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        for(int i=1;i<=n;i++){
            if(i%7==0 && i%5!=0){
                System.out.println("divisible by 7"+"="+i);
                count++;
            }
        }
           System.out.println(count);
       
    }
    
}
