package Patterns.before_patterns;

public class multiplicationgrid {
    public static void main(String[] args) {
        int rows=4;
        int cols=4;
      // outer loop that will create rows
      for(int i=1;i<=rows;i++){
        //inner loop that will create cols
        for(int j=1;j<=cols;j++){
            System.out.print(j *i+ " ");
            
        }
        System.out.println();
      }
    }
    
}


