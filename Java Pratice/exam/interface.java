package exam;

 interface animal{
    void eat();
 }
 class dog implements animal{
    public void eat(){
        System.out.println("dogs eat meats");
    }
    public static void main(String[] args) {
        animal obj =new dog();
        obj.eat();
    }

}
