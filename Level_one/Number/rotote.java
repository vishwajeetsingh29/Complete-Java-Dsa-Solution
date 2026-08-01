package Level_one.Number;
import java.util.*;
public class rotote { 
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        int digit=input.nextInt();
        int count=0;
        for(int i=0; i<digit;i++){
            while (digit>0) {
                count++;
                digit=digit/10;
                
            }
        }
    }
    
}
