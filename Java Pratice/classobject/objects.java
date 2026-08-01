package classobject;

public class objects {
int a =21;
String name ="vishwajeet";
void display(){
    System.out.println("Name:"+name + " age "+ a);
}
}
class Innerobjects {
    public static void main(String[] args) {
        objects create=new objects();
        create.display();
    }

    
}