package DSA.Array.missing_num.practice;

import java.util.Scanner;

public class Practice {
public static int missing_num(int arr[]){
    int n=arr.length;
     for(int i=0;i<=n;i++){
        boolean found= false;
        for(int j=0;j<n;j++){
            if(arr[j]==i){
                found =true;
                break;
            }
        }
        if(!found){
            return i;
        }
        
     }
     return -1;
}
    public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    int a=input.nextInt();
    int arr[]=new int[a];
    for(int i=0;i<arr.length;i++){
        arr[i]=input.nextInt();
    }
    int result=missing_num(arr);
    System.out.println(result);




    }
}