package Level.Break;
import java.util.*;
public class sumFiveInput_skip_zero{
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int sum=0; 
    for(int i=0;i<5;i++){
        int num=sc.nextInt();
        if(num==0){
            continue;
        }
        sum+=num;
    }
    System.out.println(sum);
    }
}