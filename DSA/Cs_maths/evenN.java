package DSA.Cs_maths;
import java.util.*;
public class evenN {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the numbers from Which Want know Even and odd: ");
        int x=input.nextInt();
        for(int i=0;i<=x;i++){
            if(i%2==0){
                System.out.println( i + " Even Number");
            }
            else{
                System.out.println( i + " Odd Numbers");
            }

        }
        input.close();
            
        }
    }

