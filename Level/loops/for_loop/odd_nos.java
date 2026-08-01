package Level.loops.for_loop;
import java.util.*;
public class odd_nos {
    public static void main(String[] args) {
        Scanner ot=new Scanner(System.in);
        int n=ot.nextInt();
        for(int i=0;i<=n;i++){
            if(i%2!=0){
                System.out.println("odd Number:"+i);

            }
            else{
                System.out.println("Not odd Number:"+i);
            }
        }
    }
    
}
