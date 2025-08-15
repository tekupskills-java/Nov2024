package ThreadProgramming;

public class ImplementsRunnable implements Runnable{

    @Override
    public void run() { //Running
        System.out.println("Thread is in Running state " + " with name "+Thread.currentThread().getName());

        try {
            Thread.sleep(3000);    //Blocked
        } catch (InterruptedException e) {
            System.out.println("In catch block");
        }
        System.out.println("Test message");
        //show();
    }

    void show(){
        System.out.println("Calling this method from run() method");
    }

    public static void main(String[] args) {
        ImplementsRunnable runnable = new ImplementsRunnable();   //Runnable
        Thread thread = new Thread(runnable); //New
        thread.setName("Thread1");
        thread.start();  //Runnable

    }
}
