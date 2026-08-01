package Level.loops.Do_While;
import java.util.*;
public class takeuntli_zero_printlargest {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int num;
        int largest=Integer.MIN_VALUE;
        do{
            System.out.println("Enter a number until zero");
            num=input.nextInt();
            if(num!=0 && num>largest){
                largest=num;
            }
        }
        while(num!=0);
            if(largest==Integer.MIN_VALUE){
                System.out.println("No numbers were entered");
            }
            else{
                System.out.println("Largest number="+largest);
            }
        }
    }

    

