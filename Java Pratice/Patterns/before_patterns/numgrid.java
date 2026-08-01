package Patterns.before_patterns;

public class numgrid {
    public static void main(String[] args) {
        int rows=4;
        int cols=4;
        int num=1;
      // outer loop that will create rows
      for(int i=1;i<=rows;i++){
        //inner loop that will create cols
        for(int j=1;j<=cols;j++){
            System.out.print(num + " ");
            num++;
        }
        System.out.println();
      }
    }
    
}
