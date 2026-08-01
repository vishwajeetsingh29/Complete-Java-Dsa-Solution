package exam;

 class threadclass extends Thread{
    public void run(){
        for(int i=1; i <=5;i++){
            System.out.println(Thread.currentThread().getName()+ "-count:"+i);
        }
    }
    public static void main(String[] args) {
        threadclass t1=new threadclass();
        threadclass t2=new threadclass();
        t1.start();
        t2.start();
    }
}
