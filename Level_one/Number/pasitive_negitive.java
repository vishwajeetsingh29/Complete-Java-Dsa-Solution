package Level_one.Number;
import java.util.*;

public class pasitive_negitive {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int a=input.nextInt();
        if(a>0){
            System.out.println("Positive Numbers");
        }
        else if(a==0){
            System.out.println("Zero");
        }
        else{
            System.out.println("Negitive");
        }
        
    }
}
