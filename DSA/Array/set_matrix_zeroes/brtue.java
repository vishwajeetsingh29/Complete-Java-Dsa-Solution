package DSA.Array.set_matrix_zeroes;

import java.util.Scanner;

public class brtue {
    public void setzeroes(int [][]matrix){
        int n=matrix.length;
        int m=matrix[0].length;

        //Mark rows and columns
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){

                if(matrix[i][j]==0){

                    //Mark row 
                    for(int k=0;k<m;k++){
                        if(matrix[i][k]!=0){
                            matrix[i][k]=-1;

                        }
                    }
                    //mark columns
                    for(int k=0;k<n;k++){
                        if(matrix[k][j]!=0){
                            matrix[k][j]=-1;
                        }
                    }
                }
            }
        }
        //convert -1 to 0
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]==-1){
                    matrix[i][j]=0;
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int m=input.nextInt();
        int [][] matrix=new int[n][m];
        //input for matrix
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                matrix[i][j]=input.nextInt();
            }
        }

        brtue sol = new brtue();

        // modify matrix
        sol.setzeroes(matrix);
        for(int []row:matrix){
            for(int val:row){
                System.out.print(val+ " ");
            }
            System.out.println();
        }
    }
    
}
