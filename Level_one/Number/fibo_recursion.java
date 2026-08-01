package Level_one.Number;
import java.util.*;
public class fibo_recursion {
    //recursive function
   public  static int fibo_recursion(int n){
    //base case
    if(n==0 ||n==1){
        return n;
    }
    return fibo_recursion(n-1)+fibo_recursion(n-2);

    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        for(int i=0;i<n;i++){
            System.out.println(fibo_recursion(i)+" ");
        }
    }
    
}