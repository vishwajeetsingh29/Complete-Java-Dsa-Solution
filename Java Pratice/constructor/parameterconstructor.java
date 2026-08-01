package constructor;

public class parameterconstructor {
    int x;
    int y;
    parameterconstructor(int a, int b){
         x=a;
         y=b;

    }
   void display(){
    System.out.println("addition of Two Numbers:"+ (x+y));

   }
   public static void main(String[] args) {
    parameterconstructor obj=new parameterconstructor(20, 30);
    obj.display();
   }   
}
