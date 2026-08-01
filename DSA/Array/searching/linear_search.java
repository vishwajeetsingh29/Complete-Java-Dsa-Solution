package DSA.Array.searching;

import java.util.Scanner;

public class linear_search {

    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int n=input.nextInt();
        int arr[]=new int[n];
        System.out.println("target");
        int target=input.nextInt();
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }

        int index=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                index=i;
                break;
            }
        }
        if(index!=-1){
            System.out.println("element found at :" + index);
        }

       else{
        System.out.println("element not found");
       }
    }
}