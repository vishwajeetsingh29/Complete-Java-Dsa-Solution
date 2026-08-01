package DSA.Array.Question;

import java.util.ArrayList;
import java.util.Scanner;

public class movezero_to_end {
 public static void movezero_to_end(int arr[]){
    ArrayList<Integer> nonzero=new ArrayList<>();
    int zerocount=0;
    //traverse
    for(int i=0;i<arr.length;i++){
        if(arr[i]!=0){
            nonzero.add(arr[i]);
        }
        else{
            zerocount++;
        }
    }
    //copy non-zero elements 
    int index=0;
    for(int num:nonzero){
        arr[index]=num;
         index++;

    }
    //move zero in back of the array
    while(zerocount>0){
       arr[  index]=0;
        index++;
        zerocount--;
    }

 }

 public static void main(String[] args) {
    Scanner input =new Scanner(System.in);
    int n=input.nextInt();
    int arr[]=new int[n];
    for(int i=0;i<arr.length;i++){
        arr[i]=input.nextInt();
    }
    movezero_to_end(arr);
    for(int num:arr){
        System.out.print(num+" ");
    }


 }
}



