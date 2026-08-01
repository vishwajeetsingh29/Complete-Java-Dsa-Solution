package method.methodoverloading;

public class methodoverload {
      void display(){
        System.out.println("No parameter");
    }
   void display(int a ){
    System.out.println("One parameter:" +a );
   }
    void display( int a, int b){
        System.out.println("Two Parameter:" + a+", "+b);
    }
    public static void main(String[] args) {
        methodoverload myobj =new methodoverload();
        myobj.display();
        myobj.display(11);
        myobj.display(20, 34);

    }
}
