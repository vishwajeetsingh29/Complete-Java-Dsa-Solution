package Level.Break;
import java.util.*;
public class Zero_to_Nno_divisibleByAnyNo {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    for(int i=1;i<=100;i++){
        if(i%17==0){
            break;
        }
        System.out.println(i);
    }
    
}    
}
