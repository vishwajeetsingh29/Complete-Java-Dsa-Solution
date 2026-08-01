package DSA.Array.set_matrix_zeroes;

import java.util.Scanner;

public class better {
    public void setzero(int [][]matrix){
        int n= matrix.length;
        int m=matrix[0].length;
        int[] row=new int[n];
        int [] col=new int[m];

        //row and columns
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]==0){
                    row[i]=1;
                    col[j]=1;
                }
            }
        }
        //set matrix values to 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(row[i]==1|| col[j]==1){
                    matrix[i][j]=0;
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int n=input.nextInt();
        int m=input.nextInt();
        int matrix[][]=new int[n][m];

        //input
        for(int i=0;i<n;i++){
           for(int j=0;j<m;j++){
            matrix[i][j]=input.nextInt();
           }
        }
        better obj= new better();
        obj.setzero(matrix);

        for(int []row:matrix){
            for(int val:row){
                System.out.print(val+" ");

            }
            
             System.out.println();

        }
       
        
    }
    
}
