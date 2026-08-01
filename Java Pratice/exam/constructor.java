package exam;

 
public class constructor{
    int age;
    String name;
    double n;
    double m;
    double k;
    constructor(){
        age=20;
        name="Rahul";
        System.out.println("Name of Student:"+name+"\nAge of Student:"+age);
    }
    constructor(int a , String n){
        this.age=a;
        this.name=n;
      
    }
    constructor(double n, double m , double k){
        this.n = n;
        this.m = m;
        this.k = k;
    }
 void display(){
      System.out.println("Name of Student:"+name+"\nAge of Student"+age);
       System.out.println("Addition of Float value:" +(this.n+this.m+this.k));
     
 }
}
class operation{
    public static void main(String[] args) {
        constructor obj=new constructor(9, "vishwajeet");
        constructor obj1=new constructor();
        constructor obj2=new constructor(90.89,78.90,75.86);
      
        obj.display();
        obj2.display();
    }
}