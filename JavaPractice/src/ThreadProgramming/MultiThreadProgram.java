package ThreadProgramming;

public class MultiThreadProgram extends Thread{
    public static void main(String[] args) {
        MultiThreadProgram thread1 = new MultiThreadProgram();
        thread1.setName("Thread1");
        MultiThreadProgram thread2 = new MultiThreadProgram();
        thread2.setName("Thread2");
        thread1.start();
        thread2.start();
    }//result  => consistent
    //synchronized method
    //synchronized block

    //bank account  => reading multiple threading allow
    //              => writing is permitted for single thread

    @Override
    public synchronized void run() {
        synchronized (MultiThreadProgram.this){  //acquiring lock on an object
            for (int i = 0; i < 3; i++){
                System.out.println("Currently executing thread is "+Thread.currentThread().getName());
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    System.out.println("In catch block");
                }
            }
        }

        for (int a = 0; a < 2; a++){
            System.out.println("Test message");
        }
    }
}
