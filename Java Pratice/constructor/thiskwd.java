package constructor;

public class thiskwd {
    
    String name;
    int age ;

    thiskwd(String n, int a){
        this.name =n;
        this.age=a;

    }
   
    void test(){
        System.out.println("Name :"+name+ "\nAge:"+age  );
    }
    public static void main(String[] args) {
        copy obj = new copy("vishwajeet",22);
   obj.test();
    }
    
}

