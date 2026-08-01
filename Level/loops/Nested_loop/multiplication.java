package Level.loops.Nested_loop;
import java.util.*;
public class multiplication {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<=n;i++){
            System.out.println("Table of"+i);
            for(int j=1;j<=n;j++){
                System.out.println(i+"x"+j+"="+(i*j));
            }
            System.out.println();
        }
    }
    
}
