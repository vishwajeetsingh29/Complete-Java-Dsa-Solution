package DSA.recursion;
import java.util.*;
public class factorial {
    public static int  calfact(int n){
        if(n==1 || n==0){
            return 1;
        }
        int fact= calfact(n-1);
        int res=n*fact;
        return res;

    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int ans=calfact(n);
        System.out.println(ans);
    }
    
}
