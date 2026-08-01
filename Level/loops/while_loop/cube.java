package Level.loops.while_loop;
import java.util.*;
public class cube {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the Number");
        int n=input.nextInt();
        for(int i=0;i<=n;i++){
            int cube=i*i*i;
            System.out.println("Cube of a number:"+i+"="+cube);
        }
    }
    
}
