package Level.loops.Nested_loop;
import java.util.*;
public class pythagrean_triangle {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();

        for(int a=1; a<=n;a++){
            for(int b=a; b<=n;b++){
                for(int c=b;c<=n;c++){
                    if(a*a+b*b==c*c){
                        System.out.println(a+" "+b+" "+c);
                    }
                }
            }
        }
        
    }
    
}
