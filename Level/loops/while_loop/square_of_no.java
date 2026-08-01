package Level.loops.while_loop;
import java.util.*;
public class square_of_no {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);

        System.out.print("Enter number: ");
        int n=input.nextInt();
       // int [] arr=new int[n];
        for(int i=0;i<=n;i++){
            int sq=i*i;
            System.out.println("Sq of number"+i+"="+sq);
        }
    }
    
}
