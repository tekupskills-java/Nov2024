package ThreadProgramming;

import java.util.ArrayList;
import java.util.List;

public class MultipleThreads extends Thread {

    public static void main(String[] args) throws InterruptedException {
        MultipleThreads thread1 = new MultipleThreads();  //
        thread1.setName("Thread001");
        MultipleThreads thread2 = new MultipleThreads();
        thread2.setName("Thread002");
        MultipleThreads thread3 = new MultipleThreads();  //
        thread3.setName("Thread003");
        /*thread1.setPriority(Thread.MAX_PRIORITY);
        thread2.setPriority(Thread.MIN_PRIORITY);
        thread3.setPriority(Thread.NORM_PRIORITY);*/
        thread1.start();  //Runnable
        //thread1.join();
        thread2.start();  //Runnable
        //thread2.join();
        thread3.start();  //Runnable

       // synchronized
        //Dead lock
        //producer consumer


    }

    @Override
    public void run() {
        System.out.println("Test message "+Thread.currentThread().getName());
        List<String> list = new ArrayList<>();
        list.add("Test");
        list.add("Test");
        list.remove("Java");
        list.add("Java");
        list.add("Java");
        list.remove("Test");
        //CME   =>
    }
}
