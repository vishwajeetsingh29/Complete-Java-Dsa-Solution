package exam;

public class demomethod {
   void add(int a , int b){
    System.out.println("Addition of two numbers:" +(a+b));
    return ;

  }    
  void add(int a , int b,int c){
    System.out.println("Addition of two numbers"+(a+b+c));
  }
  void add(float a, float b, float c){
    System.out.println("Addition of float Numbers:");
  }
  public class operation{
  public static void main(String[] args) {
    demomethod obj=new demomethod();
    obj.add(20, 30);
    obj.add(34, 89);
  }
}
}