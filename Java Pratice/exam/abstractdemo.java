package exam;

abstract class abstractdemo {
    abstract void start();
    void stop(){
        System.out.println("Vehicle stopped");
    }
}
    class bike extends abstractdemo{
        void start(){
            System.out.println("Bike start with kicks");
        }

    }
    class test{
    public static void main(String[] args) {
        abstractdemo obj=new bike();
        obj.stop();
        obj.start();
    }
    
    }
