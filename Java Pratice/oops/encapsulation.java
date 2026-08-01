package oops;

public class encapsulation {
    private int age;
    public void setAge(int a){
        if (a>0) {
            age = a;
        } else {
            System.out.println("Invalid Age!");
        }
    }
    
    public int getAge(){
        return age;
    }

    public static class Innerencapsulation {
        public static void main(String[] args) {
            encapsulation s=new encapsulation();
            s.setAge(22);
            System.out.println(s.getAge());
        }
    
        
    }
}
