package constructor;

public class copy {
    String name;
    int age ;

    copy(String n, int a){
       this. name =n;
       this. age=a;

    }
    copy(copy a){
        
        name = a.name;
        age = a.age;
    }
    void test(){
        System.out.println("Name :"+name+ "\nAge:"+age  );
    }
    public static void main(String[] args) {
        copy obj = new copy("vishwajeet",22);
   obj.test();
    }
    
}
