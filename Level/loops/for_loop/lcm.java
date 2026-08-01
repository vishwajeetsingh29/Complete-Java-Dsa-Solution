package Level.loops.for_loop;
import java.util.*;
public class lcm {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int hcf=1;
        int min=Math.min(a,b);
        for(int i=1;i<=min;i++){
            if(a%i==0 && b%i==0){
                hcf=i;
            }
        }
        int lcm =(a*b)/hcf;
        System.out.println("LCM"+lcm);
        
    }
    
}
