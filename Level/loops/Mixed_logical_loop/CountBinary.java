package Level.loops.Mixed_logical_loop;
import java.util.*;
public class CountBinary {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            if(Integer.bitCount(i)%2==0){
                System.out.print(i+" ");
            }
        }
    }
    
}
