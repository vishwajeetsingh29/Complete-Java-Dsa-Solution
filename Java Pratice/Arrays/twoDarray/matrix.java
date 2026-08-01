package Arrays.twoDarray;
import java.util.*;
public class matrix {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int rows=input.nextInt();
        int cols=input.nextInt();
        int [][] arr=new int[rows][cols];
        try{
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                arr[i][j]=input.nextInt();

            }
        }
        }
        catch(ArrayIndexOutOfBoundsException e){
        System.out.println("❌ Error: You tried to access an invalid index!");


        }
        try{
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                System.out.print(arr[i][j]+" ");

            }
            System.out.println();

        }
    }catch(ArrayIndexOutOfBoundsException e){
        System.out.println("Error while printing: Invalid index accessed!");
    }
        input.close();
    }
}
