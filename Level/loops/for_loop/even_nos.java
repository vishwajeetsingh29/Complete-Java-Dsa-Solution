package Level.loops.for_loop;
import java.util.*;
public class even_nos {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<=n;i++){
            if(i%2==0){
                System.out.println("Even NUmber:"+i);
            }
            else{
                System.out.println("Not Even NUmber:"+i);
            }
        }
    }
    
}
