package constructor;

public class constructoroverloading {
    
    constructoroverloading(){
        int a=30;
        int b=40;

        System.out.println("addition of two no:"+(a+b));
    }
    constructoroverloading(int a, int b , int c){
        System.out.println("addition of three no's:"+(a+b+c));
    }
    constructoroverloading(int a, int b){
        System.out.println("addition of two No's:"+(a+b));

    }
  void display(){
    System.out.println("display overloading");
  }
}
class show{
    public static void main(String[] args) {
        constructoroverloading obj1=new constructoroverloading(100,20);
        constructoroverloading obj2=new constructoroverloading(120,30,50);
        constructoroverloading obj3=new constructoroverloading();
        obj1.display();
        obj2.display();
        obj3.display();


    }
}