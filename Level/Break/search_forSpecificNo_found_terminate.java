package Level.Break;
import java.util.*;
public class search_forSpecificNo_found_terminate {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int key=sc.nextInt();
        for(int i=0;i<=n;i++){
            if(key==i){
                break;
            }
            System.out.println(i);
        }

    }
    
}
