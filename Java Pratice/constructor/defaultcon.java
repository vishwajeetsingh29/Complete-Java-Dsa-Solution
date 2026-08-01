package constructor;

public class defaultcon {
    String name;
    int age;
    public defaultcon(){
        name = "unknown";
        age = 0;
    }
    void display(){
        System.out.println("Name :"+name+" Age :"+age);
    }
    public static void main(String[] args) {
        defaultcon obj = new defaultcon();
        obj.display();
        
    }
    
}
