package Level_one.Number;
import java.util.*;
public class pattern {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
    int n=input.nextInt();
    for(int i=1;i<=n;i++){
        for(int j=i;j>=1;j--){
            System.out.print(j);
        }
        System.out.println();
    }
    
    }
}
