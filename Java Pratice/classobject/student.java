package classobject;

class student {
    String name;
    int age;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }


    public static void main(String[] args) {
        student s1 = new student();   // object creation
        s1.name = "Vishwajeet";

        s1.age = 22;
        s1.display();

    }
}