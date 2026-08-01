package Level.loops.for_loop;
import java.util.*;
public class factors_ofNos {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<n;i++){
             if(n%i==0){
            System.out.println(i);
        }
        }
       
    }
    
}
