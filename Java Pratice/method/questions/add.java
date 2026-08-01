package method.questions;

public class add {
    public void addition(int a , int b){
   
    System.out.println("Addition of Two Numbers:" + (a+b));
    }


   public void subs( int a, int b){
    System.out.println("Substraction:"+(a-b));
}


        public static void main(String[] args) {
            add obj=new add();
            obj.addition(25, 30);
            obj.subs(30, 10);
        }
    
        
    }
