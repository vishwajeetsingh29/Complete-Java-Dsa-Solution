package constructor;

public class overlaoding {
    String name;
    int age;
     overlaoding(){
        name= " Singh";
        age=21;
    }
    overlaoding(String n){
        name=n ;
        age = 0;
    }
    overlaoding(String n, int a){
        name=n;
        age= a;

    }
    
    void test(){
        System.out.println("Name:"+name+ "\n Age"+age);
    }
    public static void main(String[] args) {
        overlaoding obj=new overlaoding();
        overlaoding obj1=new overlaoding("Vishwajeet singh",21);
         overlaoding obj2=new overlaoding("Hritik" ,21);
        
        obj.test();
        obj1.test();
        obj2.test();
    }
}
