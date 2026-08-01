package Level.loops.Nested_loop;
import java.util.Scanner;
import java.util.*;
public class matrix_sum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int row=sc.nextInt();
        int col=sc.nextInt();
        int [][]arr=new int[row][col];

        
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                arr[i][j]=sc.nextInt();
            }
        }
            System.out.println("Matrix:");
            for(int i=0;i<row;i++){
                for(int j=0;j<col;j++){
                    System.out.print(arr[i][j]+" ");
                }
                System.out.println();
            }
            //rows sum
            System.out.println("rows sum");
            for(int i=0;i<row;i++){
                int sum=0;
                for(int j=0;j<col;j++){
                    sum+=arr[i][j];
                }
                System.out.println("row"+(i+1)+"="+sum);
            }
            System.out.println("column sums");
            for(int j=0;j<col;j++){
                int sum=0;
                for(int i=0;i<row;i++){
                    sum+=arr[i][j];
                }
                System.out.println("col"+(j+1)+"="+sum);
            }

        }
    }
    

