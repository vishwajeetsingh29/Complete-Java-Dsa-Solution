package DSA.Cs_maths;
import java.util.*;
public class primeno {
 public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    int num=input.nextInt();
    int count=0;
    for(int i=1; i<=num;i++){
        if(num%i==0){
            count++;
        }
    }
    if(count==2){
        System.out.println("prime");
    }
    else 
    {
        System.out.println("not prime");
    }

 }
}
