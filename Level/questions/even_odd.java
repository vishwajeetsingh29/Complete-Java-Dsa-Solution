package Level.questions;

import java.util.Scanner;

public class even_odd {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        int a=input.nextInt();
        int arr[]=new int[a];
        for(int i=0;i<arr.length;i++){
            arr[i]=input.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                System.out.println(arr[i]+"even number"+ i);
            }
            else{
                System.out.println(arr[i]+"odd number"+ i);
            }
        }
    }
    
}
