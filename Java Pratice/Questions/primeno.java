package Questions;
import java.util.*;
public class primeno {
    
    public static void main(String[]args){
        System.out.println("Enter Number");
        Scanner input=new Scanner(System.in);
        int n = input.nextInt();
        for(int i=2; i <n; i++ ){
            if(n%i==0){
                System.out.print("Not prime Number");

            }
        }
        System.out.println("Prime Number");
          input.close();
    }
  

}
