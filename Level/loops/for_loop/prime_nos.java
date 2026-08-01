package Level.loops.for_loop;
import java.util.*;
public class prime_nos {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        for(int i=1;i<=n;i++){
            if(i%2==0){
                count++;
            }
        }
        if(count==2){
            System.out.println("yes");
        }
        else{
            System.out.println("no");
        }
    }
    
}
