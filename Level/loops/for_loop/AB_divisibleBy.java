package Level.loops.for_loop;
import java.util.*;
public class AB_divisibleBy {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();

        for(int i=a;i<=b;i++){
            if(i%7==0){
                System.out.println("Divisible by 7:"+i);
            }
        }
    }
    
}
