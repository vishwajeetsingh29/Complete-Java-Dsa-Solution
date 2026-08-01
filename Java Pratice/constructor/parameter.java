package constructor;

public class parameter {
    String name;
    int age;
     parameter (String n ,int a){
        name = n;
         age = a;
    }
    void addition(){
        System.out.println("Name:"+name + "Age: "+age);
    }
    public static void main(String[] args) {
        parameter obj = new parameter("viswajeet\n", 10);
        obj.addition();
    }


    
}
