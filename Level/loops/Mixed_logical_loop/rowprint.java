package Level.loops.Mixed_logical_loop;
import java.util.*;
public class rowprint {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
            System.out.print(i*i+ " ");
        }
         System.out.println();
    }
       
    }
}
