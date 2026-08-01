package Level_one.Number;


import java.util.*;
public class Armstrong {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int num=input.nextInt();
        int original=num;
        int count=0;
        while(num>0){
            count++;
          num=  num/10;
        }
        num=original;
        int sum=0;
        while(num>0){
            int digit=num%10;
            int power =1;
            for(int i=0;i<count;i++){
                power =power *digit;
            }
            sum += power;
            num=num/10;
        }
        if(sum==original){
            System.out.println("Armstrong number");
        }

        else{
            System.out.println("Not an Armstrong Number");
        }


    }
    
}
