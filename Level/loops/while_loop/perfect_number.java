package Level.loops.while_loop;
import java.util.*;
public class perfect_number {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num=input.nextInt();
         
        int sum=0;

        //factor
        for(int i=1;i<num;i++){
            if(num%i==0){
                sum=sum+i;
            }
        }
        //checking perfect number
        if(sum==num){
            System.out.println(num+" is a Perfect Number");
        }
        else{
            System.out.println(num +"is Not a perfect Number");
        }

    }
    
}
