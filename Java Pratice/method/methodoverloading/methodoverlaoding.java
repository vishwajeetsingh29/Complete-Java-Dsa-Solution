package method.methodoverloading;

public class methodoverlaoding {
    public void add(int a , int b){
        System.out.println("Addition of Two Numbers:"+(a+b));
    }
    public void add(int a, int b, int c){
        System.out.println("Addition of three Numbers:"+ (a+b+c));
    }
    
    public void add(double a, double b, double c){
        System.out.println("Addition of Float Numbers:"+(a+b+c));

    }
    public static void main(String[] args) {
        methodoverlaoding obj1=new methodoverlaoding();
        obj1.add(20, 30);
      methodoverlaoding obj2=new methodoverlaoding();
      obj2.add(45, 90, 40);
     methodoverlaoding obj3=new methodoverlaoding();
     obj3.add(24.565, 30.678, 20.234);



    }
}
