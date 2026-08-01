package Level.loops.while_loop;
import java.util.*;
public class lcm {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n1=input.nextInt();
        int n2=input.nextInt();

        int max;
        //find bigger number
        if(n1>n2){
            max=n1;
        }
        else{
            max=n2;
        }
        //lcm
        while(true){
            if(max%n1== 0 && max %n2==0){
                System.out.println("LCM="+max);
                break;
            }
            max++;
        }
    }
    
}
