package os;

public class deadlocksemulation {
    public static void main(String[] args) {
        Object r1 = new Object();
        Object r2 = new Object();

        Thread t1 = new Thread(() -> {
            synchronized (r1) {
                System.out.println("Thread 1 locked r1");
                try { Thread.sleep(100); } catch (Exception e) {}

                synchronized (r2) {
                    System.out.println("Thread 1 locked r2");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (r2) {
                System.out.println("Thread 2 locked r2");
                try { Thread.sleep(100); } catch (Exception e) {}

                synchronized (r1) {
                    System.out.println("Thread 2 locked r1");
                }
            }
        });

        t1.start();
        t2.start();
    
}
}
