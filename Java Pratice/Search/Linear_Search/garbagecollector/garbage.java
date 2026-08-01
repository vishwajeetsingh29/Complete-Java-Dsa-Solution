package Search.Linear_Search.garbagecollector;

public class garbage {
    int x;
 garbage (int a ){
    this.x = a;
    System.out.println("assigning the value of two variable"+ a);

 }  
 @Override
protected void finalize() throws Throwable {
    System.out.println("Garbage collected for object with value: " + x);
}
 @SuppressWarnings("unused")
 public static void main(String[] args) {
    garbage obj= new garbage(10);
    garbage obj2= new garbage (20);
    obj=null;
    obj2=null;
    System.gc();
    System.out.println("ENd of main method");
 }

}
