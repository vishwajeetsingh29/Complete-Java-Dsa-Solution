package os;
class Resource {
    synchronized void use(String name) {
        System.out.println(name + " using resource safely");
        try { Thread.sleep(100); } catch (Exception e) {}
    }
}

class MyThread extends Thread {
    Resource r1, r2, r3,r4;

    MyThread(Resource r1, Resource r2 ,Resource r3,Resource r4) {
        this.r1 = r1;
        this.r2 = r2;
        this.r3= r3;
        this.r4= r4;
    }

    public void run() {
        synchronized (r1) {
            synchronized (r2) {
                System.out.println(Thread.currentThread().getName() + " executed safely");
            }
        }
    }
}

public class DeadlockPrevention {
    public static void main(String[] args) {
        Resource r1 = new Resource();
        Resource r2 = new Resource();
        Resource r3 = new Resource();
        Resource r4 = new Resource();

        MyThread t1 = new MyThread(r1, r2,r3,r4);
        MyThread t2 = new MyThread(r1, r2,r3,r4);
        MyThread t3 = new MyThread(r1, r2,r3,r4); 
        MyThread t4 = new MyThread(r1, r2,r3,r4);// same order → no deadlock


        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}