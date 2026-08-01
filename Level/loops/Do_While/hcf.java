package Level.loops.Do_While;
import java.util.*;
public class hcf {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int min;
        if(a<b){
            min=a;
        }
        else{
            min=b;
        }
        int i=min;
        do{
             if(a%i==0 && b%i==0){
                System.out.println("HCF :"+i);
                break;
             }
             i--;
        }
        while(i>=1);
    }
    
}
