package DSA.Array.set_matrix_zeroes;
import java.util.*;
public class optimal {
    public void set_matrix_zeroes(int [][]matrix){
        boolean firstrow=false, firstcol=false;

        //set markers in first row and first column 
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j]==0){
                    if(i==0){
                        firstrow=true;
                    }
                    if(j==0){
                        firstcol=true;
                    }
                    matrix[i][0]=0;
                    matrix[0][j]=0;
                }
       
            }
        }
         // replace inner matrix
        for(int i=1;i<matrix.length;i++){
            for(int j=1;j<matrix[0].length;j++){
                if(matrix[i][0]==0||matrix[0][j]==0){
                    matrix[i][j]=0;
                }
            }
            
        }
        //last remaining checks
        if(firstrow){
            for(int j=0;j<matrix[0].length;j++){
                matrix[0][j]=0;
            }
        }
        if(firstcol){
            for(int i=0;i<matrix.length;i++){
                matrix[i][0]=0;
            }
        }

    }

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int m=input.nextInt();
        int [][] matrix=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                matrix[i][j]=input.nextInt();
            }
        }
        optimal obj=new optimal();
        obj.set_matrix_zeroes(matrix);

        for(int[] row:matrix){
            for(int val:row){
                System.out.print(val+" ");
            }
            System.out.println();
        }
    }
}


