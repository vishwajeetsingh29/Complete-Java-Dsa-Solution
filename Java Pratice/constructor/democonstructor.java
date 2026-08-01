package constructor;

public class democonstructor {
    int age;
    String name;
    democonstructor(){
    age = 10;
     name="vishwajeet";
    }
    public void display(){
        System.out.println("Name: "+ name + "\n age: " + age);
    }
    
    public static void main(String[] args) {
        democonstructor obj=new democonstructor();
        obj.display();
    }
}
